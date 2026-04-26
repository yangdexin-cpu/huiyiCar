package com.example.huiyicar.controller;

import com.example.huiyicar.entity.User;
import com.example.huiyicar.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.codec.digest.DigestUtils;
import com.example.huiyicar.util.FileUtil;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private CarBrandService carBrandService;
    @Autowired
    private CarInfoService carInfoService;
    @Autowired
    private FavoriteService favoriteService;
    @Autowired
    private HistoryService historyService;
    @Autowired
    private CompareService compareService;

    @GetMapping("/register")
    public String registerPage() {
        return "user/register";
    }

    @PostMapping("/register")
    @ResponseBody
    public String register(@RequestParam String phone, @RequestParam String password,
                          @RequestParam String nickname) {
        try {
            userService.register(phone, password, nickname);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/login")
    public String loginPage() {
        return "user/login";
    }

    @PostMapping("/login")
    @ResponseBody
    public String login(@RequestParam String phone, @RequestParam String password,
                      HttpSession session) {
        try {
            User user = userService.login(phone, password);
            session.setAttribute("user", user);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("user");
        return "redirect:/";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/user/login";
        }
        user = userService.findById(user.getId());
        model.addAttribute("user", user);
        model.addAttribute("activeMenu", "profile");
        return "user/profile";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestParam(required = false) String nickname,
                       @RequestParam(required = false) String password,
                       @RequestParam(required = false) String oldPassword,
                       @RequestParam(required = false) MultipartFile avatarFile,
                       @RequestParam(required = false) String avatar,
                       HttpSession session) {
        try {
            User sessionUser = (User) session.getAttribute("user");
            if (sessionUser == null) {
                return "error: 未登录";
            }
            User dbUser = userService.findById(sessionUser.getId());
            User user = new User();
            user.setId(dbUser.getId());
            if (nickname != null && !nickname.isEmpty()) {
                user.setNickname(nickname);
            }
            if (password != null && !password.isEmpty()) {
                if (oldPassword == null || oldPassword.isEmpty()) {
                    return "error: 请输入旧密码";
                }
                String oldEnc = DigestUtils.sha256Hex(DigestUtils.sha256Hex(oldPassword));
                if (!oldEnc.equals(dbUser.getPassword())) {
                    return "error: 旧密码错误";
                }
                user.setPassword(password);
            }
            if (avatarFile != null && !avatarFile.isEmpty()) {
                String url = FileUtil.uploadFile(avatarFile);
                user.setAvatar(url);
            } else if (avatar != null && !avatar.isEmpty()) {
                user.setAvatar(avatar);
            }
            userService.update(user);
            session.setAttribute("user", userService.findById(user.getId()));
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/favorites")
    public String favorites(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/user/login";
        }
        List<com.example.huiyicar.entity.Favorite> favorites = favoriteService.findByUserId(user.getId());
        model.addAttribute("favorites", favorites);
        model.addAttribute("activeMenu", "favorites");
        return "user/favorites";
    }

    @PostMapping("/favorite/add")
    @ResponseBody
    public String addFavorite(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "error: 请先登录";
        }
        try {
            favoriteService.addFavorite(user.getId(), carId);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/favorite/remove")
    @ResponseBody
    public String removeFavorite(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "error: 请先登录";
        }
        try {
            favoriteService.removeFavorite(user.getId(), carId);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/history")
    public String history(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        List<com.example.huiyicar.entity.History> histories;
        if (user != null) {
            histories = historyService.findByUserId(user.getId());
        } else {
            histories = historyService.findByGuest();
        }
        model.addAttribute("histories", histories);
        model.addAttribute("activeMenu", "history");
        return "user/history";
    }

    @PostMapping("/history/remove")
    @ResponseBody
    public String removeHistory(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        try {
            int result = historyService.deleteByUserIdAndCarId(user != null ? user.getId() : null, carId);
            if (result > 0) {
                return "success";
            } else {
                return "error: 删除失败，历史记录不存在";
            }
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/history/clear")
    @ResponseBody
    public String clearHistory(HttpSession session) {
        User user = (User) session.getAttribute("user");
        try {
            historyService.clearByUserId(user != null ? user.getId() : null);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/compare")
    public String compare(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        List<com.example.huiyicar.entity.Compare> compares;
        if (user != null) {
            compares = compareService.findByUserId(user.getId());
        } else {
            compares = compareService.findByGuest();
        }
        model.addAttribute("compares", compares);
        model.addAttribute("activeMenu", "compare");
        return "user/compare";
    }

    @PostMapping("/compare/add")
    @ResponseBody
    public String addCompare(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        try {
            compareService.addCompare(user != null ? user.getId() : null, carId);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/compare/remove")
    @ResponseBody
    public String removeCompare(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        try {
            int result = compareService.removeCompare(user != null ? user.getId() : null, carId);
            if (result > 0) {
                return "success";
            } else {
                return "error: 移除失败，车辆不存在";
            }
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}


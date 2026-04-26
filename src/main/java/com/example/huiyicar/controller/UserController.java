package com.example.huiyicar.controller;

import com.example.huiyicar.common.Result;
import com.example.huiyicar.entity.*;
import com.example.huiyicar.service.*;
import com.example.huiyicar.util.FileUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.codec.digest.DigestUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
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

    @PostMapping("/register")
    public Result<User> register(@RequestParam String phone, @RequestParam String password,
                                  @RequestParam String nickname) {
        try {
            User user = userService.register(phone, password, nickname);
            return Result.success("注册成功", user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    public Result<User> login(@RequestParam String phone, @RequestParam String password,
                               HttpSession session) {
        try {
            User user = userService.login(phone, password);
            user.setPassword(null);
            session.setAttribute("user", user);
            return Result.success("登录成功", user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("user");
        return Result.success("退出成功", null);
    }

    @GetMapping("/current")
    public Result<User> getCurrentUser(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        User dbUser = userService.findById(user.getId());
        dbUser.setPassword(null);
        return Result.success(dbUser);
    }

    @GetMapping("/profile")
    public Result<User> profile(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        User dbUser = userService.findById(user.getId());
        dbUser.setPassword(null);
        return Result.success(dbUser);
    }

    @PostMapping("/update")
    public Result<User> update(@RequestParam(required = false) String nickname,
                                @RequestParam(required = false) String password,
                                @RequestParam(required = false) String oldPassword,
                                @RequestParam(required = false) MultipartFile avatarFile,
                                @RequestParam(required = false) String avatar,
                                HttpSession session) {
        try {
            User sessionUser = (User) session.getAttribute("user");
            if (sessionUser == null) {
                return Result.error(401, "未登录");
            }
            User dbUser = userService.findById(sessionUser.getId());
            User user = new User();
            user.setId(dbUser.getId());
            if (nickname != null && !nickname.isEmpty()) {
                user.setNickname(nickname);
            }
            if (password != null && !password.isEmpty()) {
                if (oldPassword == null || oldPassword.isEmpty()) {
                    return Result.error("请输入旧密码");
                }
                String oldEnc = DigestUtils.sha256Hex(DigestUtils.sha256Hex(oldPassword));
                if (!oldEnc.equals(dbUser.getPassword())) {
                    return Result.error("旧密码错误");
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
            User updatedUser = userService.findById(user.getId());
            updatedUser.setPassword(null);
            session.setAttribute("user", updatedUser);
            return Result.success("更新成功", updatedUser);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/favorites")
    public Result<List<Favorite>> favorites(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        List<Favorite> favorites = favoriteService.findByUserId(user.getId());
        return Result.success(favorites);
    }

    @PostMapping("/favorite/add")
    public Result<Void> addFavorite(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        try {
            favoriteService.addFavorite(user.getId(), carId);
            return Result.success("收藏成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/favorite/remove")
    public Result<Void> removeFavorite(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        try {
            favoriteService.removeFavorite(user.getId(), carId);
            return Result.success("取消收藏成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/history")
    public Result<List<History>> history(HttpSession session) {
        User user = (User) session.getAttribute("user");
        List<History> histories;
        if (user != null) {
            histories = historyService.findByUserId(user.getId());
        } else {
            histories = historyService.findByGuest();
        }
        return Result.success(histories);
    }

    @PostMapping("/history/remove")
    public Result<Void> removeHistory(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        try {
            int result = historyService.deleteByUserIdAndCarId(user != null ? user.getId() : null, carId);
            if (result > 0) {
                return Result.success("删除成功", null);
            } else {
                return Result.error("删除失败，历史记录不存在");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/history/clear")
    public Result<Void> clearHistory(HttpSession session) {
        User user = (User) session.getAttribute("user");
        try {
            historyService.clearByUserId(user != null ? user.getId() : null);
            return Result.success("清除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/compare")
    public Result<List<Compare>> compare(HttpSession session) {
        User user = (User) session.getAttribute("user");
        List<Compare> compares;
        if (user != null) {
            compares = compareService.findByUserId(user.getId());
        } else {
            compares = compareService.findByGuest();
        }
        return Result.success(compares);
    }

    @PostMapping("/compare/add")
    public Result<Void> addCompare(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        try {
            compareService.addCompare(user != null ? user.getId() : null, carId);
            return Result.success("已加入对比", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/compare/remove")
    public Result<Void> removeCompare(@RequestParam Integer carId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        try {
            int result = compareService.removeCompare(user != null ? user.getId() : null, carId);
            if (result > 0) {
                return Result.success("移除成功", null);
            } else {
                return Result.error("移除失败，车辆不存在");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}

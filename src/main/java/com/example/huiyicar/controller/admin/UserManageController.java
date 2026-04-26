package com.example.huiyicar.controller.admin;

import com.example.huiyicar.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/user")
public class UserManageController {
    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                      @RequestParam(required = false) Integer status,
                      @RequestParam(defaultValue = "1") int pageNum,
                      @RequestParam(defaultValue = "10") int pageSize,
                      Model model) {
        model.addAttribute("pageInfo", userService.search(keyword, status, pageNum, pageSize));
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        model.addAttribute("activeMenu", "user");
        return "admin/user/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("activeMenu", "user");
        return "admin/user/add";
    }

    @PostMapping("/add")
    @ResponseBody
    public String add(@RequestParam String phone,
                      @RequestParam String password,
                      @RequestParam String nickname) {
        try {
            userService.register(phone, password, nickname);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        com.example.huiyicar.entity.User user = userService.findById(id);
        if (user == null) {
            return "redirect:/admin/user/list";
        }
        model.addAttribute("user", user);
        model.addAttribute("activeMenu", "user");
        return "admin/user/edit";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestParam Integer id,
                         @RequestParam String phone,
                         @RequestParam String nickname,
                         @RequestParam(required = false) String password) {
        try {
            com.example.huiyicar.entity.User user = new com.example.huiyicar.entity.User();
            user.setId(id);
            user.setPhone(phone);
            user.setNickname(nickname);
            if (password != null && !password.isEmpty()) {
                user.setPassword(password);
            }
            userService.update(user);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/updateStatus")
    @ResponseBody
    public String updateStatus(@RequestParam Integer id, @RequestParam Integer status) {
        try {
            userService.updateStatus(id, status);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer id) {
        try {
            userService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}


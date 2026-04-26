package com.example.huiyicar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.huiyicar.common.Result;
import com.example.huiyicar.entity.Admin;
import com.example.huiyicar.service.AdminService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public Result<Admin> login(@RequestParam String username, @RequestParam String password,
                                HttpSession session) {
        try {
            Admin admin = adminService.login(username, password);
            admin.setPassword(null);
            session.setAttribute("admin", admin);
            return Result.success("登录成功", admin);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("admin");
        return Result.success("退出成功", null);
    }

    @GetMapping("/current")
    public Result<Admin> getCurrentAdmin(HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return Result.error(401, "未登录");
        }
        admin.setPassword(null);
        return Result.success(admin);
    }

    @GetMapping("/index")
    public Result<String> index() {
        return Result.success("管理后台首页");
    }
}

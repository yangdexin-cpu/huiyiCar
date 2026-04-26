package com.example.huiyicar.controller.admin;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.huiyicar.common.Result;
import com.example.huiyicar.entity.Admin;
import com.example.huiyicar.service.AdminService;
import com.github.pagehelper.PageInfo;

@RestController
@RequestMapping("/admin/admin")
public class AdminManageController {
    @Autowired
    private AdminService adminService;

    @GetMapping("/list")
    public Result<Map<String, Object>> list(@RequestParam(required = false) String keyword,
                                              @RequestParam(required = false) Integer status,
                                              @RequestParam(defaultValue = "1") int pageNum,
                                              @RequestParam(defaultValue = "10") int pageSize) {
        Map<String, Object> result = new HashMap<>();
        PageInfo<Admin> pageInfo = adminService.search(keyword, status, pageNum, pageSize);
        result.put("pageInfo", pageInfo);
        result.put("keyword", keyword);
        result.put("status", status);
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<Admin> detail(@PathVariable Integer id) {
        Admin admin = adminService.findById(id);
        if (admin == null) {
            return Result.error("管理员不存在");
        }
        return Result.success(admin);
    }

    @PostMapping("/add")
    public Result<Admin> add(@RequestParam String username,
                            @RequestParam String password,
                            @RequestParam String name,
                            @RequestParam(required = false) String phone) {
        try {
            Admin admin = new Admin();
            admin.setUsername(username);
            admin.setPassword(password);
            admin.setName(name);
            admin.setPhone(phone);
            adminService.insert(admin);
            return Result.success("添加成功", admin);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result<Admin> update(@RequestParam Integer id,
                               @RequestParam String username,
                               @RequestParam(required = false) String password,
                               @RequestParam String name,
                               @RequestParam(required = false) String phone) {
        try {
            Admin admin = new Admin();
            admin.setId(id);
            admin.setUsername(username);
            if (password != null && !password.isEmpty()) {
                admin.setPassword(password);
            }
            admin.setName(name);
            admin.setPhone(phone);
            adminService.update(admin);
            return Result.success("更新成功", admin);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/updateStatus")
    public Result<Void> updateStatus(@RequestParam Integer id,
                                      @RequestParam Integer status) {
        try {
            adminService.updateStatus(id, status);
            return Result.success("更新状态成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/delete")
    public Result<Void> delete(@RequestParam Integer id) {
        try {
            adminService.deleteById(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}

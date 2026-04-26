package com.example.huiyicar.controller.admin;

import com.example.huiyicar.entity.Admin;
import com.example.huiyicar.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/admin")
public class AdminManageController {
    @Autowired
    private AdminService adminService;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                      @RequestParam(required = false) Integer status,
                      @RequestParam(defaultValue = "1") int pageNum,
                      @RequestParam(defaultValue = "10") int pageSize,
                      Model model) {
        model.addAttribute("pageInfo", adminService.search(keyword, status, pageNum, pageSize));
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        model.addAttribute("activeMenu", "admin");
        return "admin/admin/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "admin/admin/add";
    }

    @PostMapping("/add")
    @ResponseBody
    public String add(@RequestParam String username,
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
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        model.addAttribute("admin", adminService.findById(id));
        return "admin/admin/edit";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestParam Integer id,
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
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/updateStatus")
    @ResponseBody
    public String updateStatus(@RequestParam Integer id, @RequestParam Integer status) {
        try {
            adminService.updateStatus(id, status);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer id) {
        try {
            adminService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}


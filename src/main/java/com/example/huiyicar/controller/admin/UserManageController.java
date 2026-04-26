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
import com.example.huiyicar.entity.User;
import com.example.huiyicar.service.UserService;
import com.github.pagehelper.PageInfo;

@RestController
@RequestMapping("/admin/user")
public class UserManageController {
    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public Result<Map<String, Object>> list(@RequestParam(required = false) String keyword,
                                              @RequestParam(required = false) Integer status,
                                              @RequestParam(defaultValue = "1") int pageNum,
                                              @RequestParam(defaultValue = "10") int pageSize) {
        Map<String, Object> result = new HashMap<>();
        PageInfo<User> pageInfo = userService.search(keyword, status, pageNum, pageSize);
        result.put("pageInfo", pageInfo);
        result.put("keyword", keyword);
        result.put("status", status);
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<User> detail(@PathVariable Integer id) {
        User user = userService.findById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    @PostMapping("/add")
    public Result<User> add(@RequestParam String phone,
                           @RequestParam String password,
                           @RequestParam String nickname) {
        try {
            userService.register(phone, password, nickname);
            return Result.success("添加成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result<User> update(@RequestParam Integer id,
                              @RequestParam String phone,
                              @RequestParam String nickname,
                              @RequestParam(required = false) String password) {
        try {
            User user = new User();
            user.setId(id);
            user.setPhone(phone);
            user.setNickname(nickname);
            if (password != null && !password.isEmpty()) {
                user.setPassword(password);
            }
            userService.update(user);
            return Result.success("更新成功", user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/updateStatus")
    public Result<Void> updateStatus(@RequestParam Integer id,
                                      @RequestParam Integer status) {
        try {
            userService.updateStatus(id, status);
            return Result.success("更新状态成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/delete")
    public Result<Void> delete(@RequestParam Integer id) {
        try {
            userService.deleteById(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}

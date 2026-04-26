package com.example.huiyicar.controller.admin;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.huiyicar.common.Result;
import com.example.huiyicar.service.FavoriteService;
import com.github.pagehelper.PageInfo;

@RestController
@RequestMapping("/admin/favorite")
public class FavoriteManageController {
    @Autowired
    private FavoriteService favoriteService;

    @GetMapping("/list")
    public Result<Map<String, Object>> list(@RequestParam(required = false) String keyword,
                                             @RequestParam(defaultValue = "1") int pageNum,
                                             @RequestParam(defaultValue = "10") int pageSize) {
        Map<String, Object> result = new HashMap<>();
        PageInfo<?> pageInfo = favoriteService.search(keyword, pageNum, pageSize);
        result.put("pageInfo", pageInfo);
        result.put("keyword", keyword);
        return Result.success(result);
    }

    @PostMapping("/delete")
    public Result<Void> delete(@RequestParam Integer id) {
        try {
            favoriteService.deleteById(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}

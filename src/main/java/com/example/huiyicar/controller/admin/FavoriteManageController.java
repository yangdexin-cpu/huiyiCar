package com.example.huiyicar.controller.admin;

import com.example.huiyicar.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/favorite")
public class FavoriteManageController {
    @Autowired
    private FavoriteService favoriteService;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                      @RequestParam(defaultValue = "1") int pageNum,
                      @RequestParam(defaultValue = "10") int pageSize,
                      Model model) {
        model.addAttribute("pageInfo", favoriteService.search(keyword, pageNum, pageSize));
        model.addAttribute("keyword", keyword);
        model.addAttribute("activeMenu", "favorite");
        return "admin/favorite/list";
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer id) {
        try {
            favoriteService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}


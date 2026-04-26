package com.example.huiyicar.controller;

import com.example.huiyicar.entity.CarInfo;
import com.example.huiyicar.entity.User;
import com.example.huiyicar.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class IndexController {
    @Autowired
    private CarBrandService carBrandService;
    @Autowired
    private CarSeriesService carSeriesService;
    @Autowired
    private CarInfoService carInfoService;
    @Autowired
    private FavoriteService favoriteService;
    @Autowired
    private HistoryService historyService;
    @Autowired
    private CompareService compareService;

    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        List<CarInfo> cars = carInfoService.findOnSale();
        if (cars.size() > 8) {
            cars = cars.subList(0, 8);
        }
        model.addAttribute("cars", cars);
        model.addAttribute("brands", carBrandService.findAll());
        model.addAttribute("activeMenu", "home");
        
        // 统计数据
        User user = (User) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("histories", historyService.findByUserId(user.getId()));
            model.addAttribute("compares", compareService.findByUserId(user.getId()));
        } else {
            model.addAttribute("histories", historyService.findByGuest());
            model.addAttribute("compares", compareService.findByGuest());
        }
        model.addAttribute("totalCars", carInfoService.findOnSale().size());
        return "index";
    }

    @GetMapping("/cars")
    public String cars(@RequestParam(required = false) String keyword,
                      @RequestParam(required = false) Integer brandId,
                      @RequestParam(required = false) Integer seriesId,
                      @RequestParam(required = false) Double minPrice,
                      @RequestParam(required = false) Double maxPrice,
                      @RequestParam(defaultValue = "1") int pageNum,
                      @RequestParam(defaultValue = "12") int pageSize,
                      Model model) {
        model.addAttribute("pageInfo", carInfoService.search(keyword, brandId, seriesId, minPrice, maxPrice, pageNum, pageSize));
        model.addAttribute("brands", carBrandService.findAll());
        model.addAttribute("keyword", keyword);
        model.addAttribute("brandId", brandId);
        model.addAttribute("seriesId", seriesId);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        return "cars";
    }

    @GetMapping("/car/{id}")
    public String carDetail(@PathVariable Integer id, HttpSession session, Model model) {
        CarInfo car = carInfoService.findById(id);
        if (car == null) {
            return "redirect:/";
        }
        model.addAttribute("car", car);
        
        User user = (User) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("isFavorite", favoriteService.isFavorite(user.getId(), id));
            historyService.addHistory(user.getId(), id);
        } else {
            historyService.addHistory(null, id);
        }
        
        return "car-detail";
    }

    @GetMapping("/brand/{brandId}")
    public String brandCars(@PathVariable Integer brandId, Model model) {
        model.addAttribute("brand", carBrandService.findById(brandId));
        model.addAttribute("cars", carInfoService.findByBrandId(brandId));
        model.addAttribute("series", carSeriesService.findByBrandId(brandId));
        return "brand-cars";
    }

    @GetMapping("/series/{seriesId}")
    public String seriesCars(@PathVariable Integer seriesId, Model model) {
        model.addAttribute("series", carSeriesService.findById(seriesId));
        model.addAttribute("cars", carInfoService.findBySeriesId(seriesId));
        return "series-cars";
    }

    @GetMapping("/brands")
    public String brands(Model model) {
        model.addAttribute("brands", carBrandService.findAll());
        model.addAttribute("activeMenu", "brands");
        return "brands";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("activeMenu", "about");
        return "about";
    }
}


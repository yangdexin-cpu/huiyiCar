package com.example.huiyicar.controller;

import com.example.huiyicar.common.Result;
import com.example.huiyicar.entity.*;
import com.example.huiyicar.service.*;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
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
    public Result<Map<String, Object>> index(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        
        List<CarInfo> cars = carInfoService.findOnSale();
        if (cars.size() > 8) {
            cars = cars.subList(0, 8);
        }
        result.put("cars", cars);
        result.put("brands", carBrandService.findAll());
        
        User user = (User) session.getAttribute("user");
        if (user != null) {
            result.put("histories", historyService.findByUserId(user.getId()));
            result.put("compares", compareService.findByUserId(user.getId()));
        } else {
            result.put("histories", historyService.findByGuest());
            result.put("compares", compareService.findByGuest());
        }
        result.put("totalCars", carInfoService.findOnSale().size());
        
        return Result.success(result);
    }

    @GetMapping("/cars")
    public Result<Map<String, Object>> cars(@RequestParam(required = false) String keyword,
                                             @RequestParam(required = false) Integer brandId,
                                             @RequestParam(required = false) Integer seriesId,
                                             @RequestParam(required = false) Double minPrice,
                                             @RequestParam(required = false) Double maxPrice,
                                             @RequestParam(defaultValue = "1") int pageNum,
                                             @RequestParam(defaultValue = "12") int pageSize) {
        Map<String, Object> result = new HashMap<>();
        PageInfo<CarInfo> pageInfo = carInfoService.search(keyword, brandId, seriesId, minPrice, maxPrice, pageNum, pageSize);
        result.put("pageInfo", pageInfo);
        result.put("brands", carBrandService.findAll());
        result.put("keyword", keyword);
        result.put("brandId", brandId);
        result.put("seriesId", seriesId);
        result.put("minPrice", minPrice);
        result.put("maxPrice", maxPrice);
        return Result.success(result);
    }

    @GetMapping("/car/{id}")
    public Result<Map<String, Object>> carDetail(@PathVariable Integer id, HttpSession session) {
        CarInfo car = carInfoService.findById(id);
        if (car == null) {
            return Result.error("车辆不存在");
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("car", car);
        
        User user = (User) session.getAttribute("user");
        if (user != null) {
            result.put("isFavorite", favoriteService.isFavorite(user.getId(), id));
            historyService.addHistory(user.getId(), id);
        } else {
            historyService.addHistory(null, id);
        }
        
        return Result.success(result);
    }

    @GetMapping("/brand/{brandId}")
    public Result<Map<String, Object>> brandCars(@PathVariable Integer brandId) {
        Map<String, Object> result = new HashMap<>();
        result.put("brand", carBrandService.findById(brandId));
        result.put("cars", carInfoService.findByBrandId(brandId));
        result.put("series", carSeriesService.findByBrandId(brandId));
        return Result.success(result);
    }

    @GetMapping("/series/{seriesId}")
    public Result<Map<String, Object>> seriesCars(@PathVariable Integer seriesId) {
        Map<String, Object> result = new HashMap<>();
        result.put("series", carSeriesService.findById(seriesId));
        result.put("cars", carInfoService.findBySeriesId(seriesId));
        return Result.success(result);
    }

    @GetMapping("/brands")
    public Result<List<CarBrand>> brands() {
        return Result.success(carBrandService.findAll());
    }

    @GetMapping("/about")
    public Result<String> about() {
        return Result.success("关于我们页面");
    }
}

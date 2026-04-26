package com.example.huiyicar.controller.admin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.huiyicar.common.Result;
import com.example.huiyicar.entity.CarSeries;
import com.example.huiyicar.service.CarBrandService;
import com.example.huiyicar.service.CarSeriesService;

@RestController
@RequestMapping("/admin/series")
public class CarSeriesController {
    @Autowired
    private CarSeriesService carSeriesService;
    @Autowired
    private CarBrandService carBrandService;

    @GetMapping("/list")
    public Result<Map<String, Object>> list(@RequestParam(required = false) Integer brandId,
                                             @RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        List<CarSeries> series = brandId != null ? carSeriesService.findByBrandId(brandId) : carSeriesService.findAll();
        if (keyword != null && !keyword.isEmpty()) {
            String kw = keyword;
            series = series.stream()
                    .filter(s -> (s.getSeriesName() != null && s.getSeriesName().contains(kw))
                            || (s.getSeriesDesc() != null && s.getSeriesDesc().contains(kw)))
                    .toList();
        }
        result.put("series", series);
        result.put("brands", carBrandService.findAll());
        result.put("brandId", brandId);
        result.put("keyword", keyword);
        return Result.success(result);
    }

    @GetMapping("/all")
    public Result<List<CarSeries>> all(@RequestParam(required = false) Integer brandId) {
        List<CarSeries> series = brandId != null ? carSeriesService.findByBrandId(brandId) : carSeriesService.findAll();
        return Result.success(series);
    }

    @GetMapping("/detail/{id}")
    public Result<Map<String, Object>> detail(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        result.put("series", carSeriesService.findById(id));
        result.put("brands", carBrandService.findAll());
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result<CarSeries> add(@RequestParam Integer brandId,
                                 @RequestParam String seriesName,
                                 @RequestParam(required = false) String seriesDesc) {
        try {
            CarSeries series = new CarSeries();
            series.setBrandId(brandId);
            series.setSeriesName(seriesName);
            series.setSeriesDesc(seriesDesc);
            carSeriesService.insert(series);
            return Result.success("添加成功", series);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result<CarSeries> update(@RequestParam Integer seriesId,
                                    @RequestParam Integer brandId,
                                    @RequestParam String seriesName,
                                    @RequestParam(required = false) String seriesDesc) {
        try {
            CarSeries series = new CarSeries();
            series.setSeriesId(seriesId);
            series.setBrandId(brandId);
            series.setSeriesName(seriesName);
            series.setSeriesDesc(seriesDesc);
            carSeriesService.update(series);
            return Result.success("更新成功", series);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/delete")
    public Result<Void> delete(@RequestParam Integer seriesId) {
        try {
            carSeriesService.deleteById(seriesId);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}

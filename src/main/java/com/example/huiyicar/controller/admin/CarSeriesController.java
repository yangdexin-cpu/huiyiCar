package com.example.huiyicar.controller.admin;

import com.example.huiyicar.entity.CarSeries;
import com.example.huiyicar.service.CarBrandService;
import com.example.huiyicar.service.CarSeriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin/series")
public class CarSeriesController {
    @Autowired
    private CarSeriesService carSeriesService;
    @Autowired
    private CarBrandService carBrandService;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) Integer brandId,
                      @RequestParam(required = false) String keyword,
                      Model model) {
        List<CarSeries> series = brandId != null ? carSeriesService.findByBrandId(brandId) : carSeriesService.findAll();
        if (StringUtils.hasText(keyword)) {
            series = series.stream()
                    .filter(s -> (s.getSeriesName() != null && s.getSeriesName().contains(keyword))
                            || (s.getSeriesDesc() != null && s.getSeriesDesc().contains(keyword)))
                    .collect(Collectors.toList());
        }
        model.addAttribute("series", series);
        model.addAttribute("brands", carBrandService.findAll());
        model.addAttribute("brandId", brandId);
        model.addAttribute("keyword", keyword);
        model.addAttribute("activeMenu", "series");
        return "admin/series/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("brands", carBrandService.findAll());
        return "admin/series/add";
    }

    @PostMapping("/add")
    @ResponseBody
    public String add(@RequestParam Integer brandId,
                     @RequestParam String seriesName,
                     @RequestParam(required = false) String seriesDesc) {
        try {
            CarSeries series = new CarSeries();
            series.setBrandId(brandId);
            series.setSeriesName(seriesName);
            series.setSeriesDesc(seriesDesc);
            carSeriesService.insert(series);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        model.addAttribute("series", carSeriesService.findById(id));
        model.addAttribute("brands", carBrandService.findAll());
        return "admin/series/edit";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestParam Integer seriesId,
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
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer seriesId) {
        try {
            carSeriesService.deleteById(seriesId);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}


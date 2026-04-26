package com.example.huiyicar.controller.admin;

import com.example.huiyicar.entity.CarBrand;
import com.example.huiyicar.service.CarBrandService;
import com.example.huiyicar.util.FileUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/admin/brand")
public class CarBrandController {
    @Autowired
    private CarBrandService carBrandService;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                       Model model) {
        List<CarBrand> brands;
        if (keyword != null && !keyword.isEmpty()) {
            brands = carBrandService.search(keyword);
        } else {
            brands = carBrandService.findAll();
        }
        model.addAttribute("brands", brands);
        model.addAttribute("keyword", keyword);
        return "admin/brand/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "admin/brand/add";
    }

    @PostMapping("/add")
    @ResponseBody
    public String add(@RequestParam String brandName,
                     @RequestParam(required = false) String brandLogo,
                     @RequestParam(required = false) MultipartFile logoFile) {
        try {
            CarBrand brand = new CarBrand();
            brand.setBrandName(brandName);
            if (logoFile != null && !logoFile.isEmpty()) {
                String logoUrl = FileUtil.uploadFile(logoFile);
                brand.setBrandLogo(logoUrl);
            } else if (brandLogo != null && !brandLogo.isEmpty()) {
                brand.setBrandLogo(brandLogo);
            }
            carBrandService.insert(brand);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        model.addAttribute("brand", carBrandService.findById(id));
        return "admin/brand/edit";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestParam Integer brandId,
                        @RequestParam String brandName,
                        @RequestParam(required = false) String brandLogo,
                        @RequestParam(required = false) MultipartFile logoFile) {
        try {
            CarBrand brand = new CarBrand();
            brand.setBrandId(brandId);
            brand.setBrandName(brandName);
            if (logoFile != null && !logoFile.isEmpty()) {
                String logoUrl = FileUtil.uploadFile(logoFile);
                brand.setBrandLogo(logoUrl);
            } else if (brandLogo != null && !brandLogo.isEmpty()) {
                brand.setBrandLogo(brandLogo);
            }
            carBrandService.update(brand);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer brandId) {
        try {
            carBrandService.deleteById(brandId);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}


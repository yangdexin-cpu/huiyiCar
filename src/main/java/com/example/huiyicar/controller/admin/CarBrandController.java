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
import org.springframework.web.multipart.MultipartFile;

import com.example.huiyicar.common.Result;
import com.example.huiyicar.entity.CarBrand;
import com.example.huiyicar.service.CarBrandService;
import com.example.huiyicar.util.FileUtil;

@RestController
@RequestMapping("/admin/brand")
public class CarBrandController {
    @Autowired
    private CarBrandService carBrandService;

    @GetMapping("/list")
    public Result<Map<String, Object>> list(@RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        List<CarBrand> brands;
        if (keyword != null && !keyword.isEmpty()) {
            brands = carBrandService.search(keyword);
        } else {
            brands = carBrandService.findAll();
        }
        result.put("brands", brands);
        result.put("keyword", keyword);
        return Result.success(result);
    }

    @GetMapping("/all")
    public Result<List<CarBrand>> all() {
        return Result.success(carBrandService.findAll());
    }

    @GetMapping("/detail/{id}")
    public Result<CarBrand> detail(@PathVariable Integer id) {
        CarBrand brand = carBrandService.findById(id);
        if (brand == null) {
            return Result.error("品牌不存在");
        }
        return Result.success(brand);
    }

    @PostMapping("/add")
    public Result<CarBrand> add(@RequestParam String brandName,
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
            return Result.success("添加成功", brand);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result<CarBrand> update(@RequestParam Integer brandId,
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
            return Result.success("更新成功", brand);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/delete")
    public Result<Void> delete(@RequestParam Integer brandId) {
        try {
            carBrandService.deleteById(brandId);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}

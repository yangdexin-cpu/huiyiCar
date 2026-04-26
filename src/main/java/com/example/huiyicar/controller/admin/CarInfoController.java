package com.example.huiyicar.controller.admin;

import java.math.BigDecimal;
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
import com.example.huiyicar.entity.Admin;
import com.example.huiyicar.entity.CarInfo;
import com.example.huiyicar.service.CarInfoService;
import com.example.huiyicar.service.CarSeriesService;
import com.example.huiyicar.service.DictionaryService;
import com.example.huiyicar.util.FileUtil;
import com.github.pagehelper.PageInfo;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/admin/car")
public class CarInfoController {
    @Autowired
    private CarInfoService carInfoService;
    @Autowired
    private CarSeriesService carSeriesService;
    @Autowired
    private DictionaryService dictionaryService;

    @GetMapping("/list")
    public Result<Map<String, Object>> list(@RequestParam(defaultValue = "1") int pageNum,
                                             @RequestParam(defaultValue = "10") int pageSize,
                                             @RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        PageInfo<CarInfo> pageInfo;
        if (keyword != null && !keyword.isEmpty()) {
            pageInfo = carInfoService.searchForAdmin(keyword, pageNum, pageSize);
        } else {
            pageInfo = carInfoService.findAll(pageNum, pageSize);
        }
        result.put("pageInfo", pageInfo);
        result.put("keyword", keyword);
        return Result.success(result);
    }

    @GetMapping("/edit/{id}")
    public Result<Map<String, Object>> editPage(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        result.put("car", carInfoService.findById(id));
        result.put("series", carSeriesService.findAll());
        result.put("conditions", dictionaryService.findByType("car_condition"));
        result.put("gearboxes", dictionaryService.findByType("gearbox"));
        result.put("drives", dictionaryService.findByType("drive"));
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result<CarInfo> add(@RequestParam Integer seriesId,
                               @RequestParam Integer carYear,
                               @RequestParam BigDecimal carMileage,
                               @RequestParam Integer conditionDictId,
                               @RequestParam Integer gearboxDictId,
                               @RequestParam Integer driveDictId,
                               @RequestParam BigDecimal carPrice,
                               @RequestParam(required = false) BigDecimal originalPrice,
                               @RequestParam String carColor,
                               @RequestParam(required = false) String carLicense,
                               @RequestParam(required = false) String carDesc,
                               @RequestParam(required = false) MultipartFile[] images,
                               @RequestParam(defaultValue = "1") Integer isOnSale,
                               HttpSession session) {
        try {
            Admin admin = (Admin) session.getAttribute("admin");
            if (admin == null) {
                return Result.error(401, "请先登录");
            }
            
            CarInfo carInfo = new CarInfo();
            carInfo.setSeriesId(seriesId);
            carInfo.setCarYear(carYear);
            carInfo.setCarMileage(carMileage);
            carInfo.setConditionDictId(conditionDictId);
            carInfo.setGearboxDictId(gearboxDictId);
            carInfo.setDriveDictId(driveDictId);
            carInfo.setCarPrice(carPrice);
            carInfo.setOriginalPrice(originalPrice);
            carInfo.setCarColor(carColor);
            carInfo.setCarLicense(carLicense);
            carInfo.setCarDesc(carDesc);
            carInfo.setIsOnSale(isOnSale);
            carInfo.setAdminId(admin.getId());
            
            if (images != null && images.length > 0) {
                List<String> imageUrls = FileUtil.uploadFiles(images);
                carInfo.setCarImages(String.join(",", imageUrls));
            }
            
            carInfoService.insert(carInfo);
            return Result.success("添加成功", carInfo);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result<CarInfo> update(@RequestParam Integer carId,
                                  @RequestParam Integer seriesId,
                                  @RequestParam Integer carYear,
                                  @RequestParam BigDecimal carMileage,
                                  @RequestParam Integer conditionDictId,
                                  @RequestParam Integer gearboxDictId,
                                  @RequestParam Integer driveDictId,
                                  @RequestParam BigDecimal carPrice,
                                  @RequestParam(required = false) BigDecimal originalPrice,
                                  @RequestParam String carColor,
                                  @RequestParam(required = false) String carLicense,
                                  @RequestParam(required = false) String carDesc,
                                  @RequestParam(required = false) MultipartFile[] images,
                                  @RequestParam Integer isOnSale) {
        try {
            CarInfo carInfo = carInfoService.findById(carId);
            if (carInfo == null) {
                return Result.error("车辆不存在");
            }
            
            carInfo.setSeriesId(seriesId);
            carInfo.setCarYear(carYear);
            carInfo.setCarMileage(carMileage);
            carInfo.setConditionDictId(conditionDictId);
            carInfo.setGearboxDictId(gearboxDictId);
            carInfo.setDriveDictId(driveDictId);
            carInfo.setCarPrice(carPrice);
            carInfo.setOriginalPrice(originalPrice);
            carInfo.setCarColor(carColor);
            carInfo.setCarLicense(carLicense);
            carInfo.setCarDesc(carDesc);
            carInfo.setIsOnSale(isOnSale);
            
            if (images != null && images.length > 0) {
                List<String> imageUrls = FileUtil.uploadFiles(images);
                String existingImages = carInfo.getCarImages();
                if (existingImages != null && !existingImages.isEmpty()) {
                    carInfo.setCarImages(existingImages + "," + String.join(",", imageUrls));
                } else {
                    carInfo.setCarImages(String.join(",", imageUrls));
                }
            }
            
            carInfoService.update(carInfo);
            return Result.success("更新成功", carInfo);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/delete")
    public Result<Void> delete(@RequestParam Integer carId) {
        try {
            carInfoService.deleteById(carId);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}

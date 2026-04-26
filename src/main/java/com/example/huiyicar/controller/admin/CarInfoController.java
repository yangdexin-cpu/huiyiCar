package com.example.huiyicar.controller.admin;

import com.example.huiyicar.entity.Admin;
import com.example.huiyicar.entity.CarInfo;
import com.example.huiyicar.service.*;
import com.example.huiyicar.util.FileUtil;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/admin/car")
public class CarInfoController {
    @Autowired
    private CarInfoService carInfoService;
    @Autowired
    private CarSeriesService carSeriesService;
    @Autowired
    private DictionaryService dictionaryService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                      @RequestParam(defaultValue = "10") int pageSize,
                      @RequestParam(required = false) String keyword,
                      Model model) {
        PageInfo<CarInfo> pageInfo;
        if (keyword != null && !keyword.isEmpty()) {
            pageInfo = carInfoService.searchForAdmin(keyword, pageNum, pageSize);
        } else {
            pageInfo = carInfoService.findAll(pageNum, pageSize);
        }
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("keyword", keyword);
        return "admin/car/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("series", carSeriesService.findAll());
        model.addAttribute("conditions", dictionaryService.findByType("car_condition"));
        model.addAttribute("gearboxes", dictionaryService.findByType("gearbox"));
        model.addAttribute("drives", dictionaryService.findByType("drive"));
        return "admin/car/add";
    }

    @PostMapping("/add")
    @ResponseBody
    public String add(@RequestParam Integer seriesId,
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
                return "error: 请先登录";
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
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        model.addAttribute("car", carInfoService.findById(id));
        model.addAttribute("series", carSeriesService.findAll());
        model.addAttribute("conditions", dictionaryService.findByType("car_condition"));
        model.addAttribute("gearboxes", dictionaryService.findByType("gearbox"));
        model.addAttribute("drives", dictionaryService.findByType("drive"));
        return "admin/car/edit";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestParam Integer carId,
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
                return "error: 车辆不存在";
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
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer carId) {
        try {
            carInfoService.deleteById(carId);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}


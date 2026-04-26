package com.example.huiyicar.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 车辆信息实体类
 */
public class CarInfo {
    private Integer carId;
    private Integer seriesId;
    private Integer carYear;
    private BigDecimal carMileage;
    private Integer conditionDictId;
    private Integer gearboxDictId;
    private Integer driveDictId;
    private BigDecimal carPrice;
    private BigDecimal originalPrice;
    private String carColor;
    private String carLicense;
    private String carDesc;
    private String carImages;
    private Integer isOnSale; // 1=在售，0=下架
    private Integer adminId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    // 关联信息
    private CarSeries series;
    private Dictionary conditionDict;
    private Dictionary gearboxDict;
    private Dictionary driveDict;
    private Admin admin;
    
    // 图片列表
    private List<String> imageList;

    public Integer getCarId() {
        return carId;
    }

    public void setCarId(Integer carId) {
        this.carId = carId;
    }

    public Integer getSeriesId() {
        return seriesId;
    }

    public void setSeriesId(Integer seriesId) {
        this.seriesId = seriesId;
    }

    public Integer getCarYear() {
        return carYear;
    }

    public void setCarYear(Integer carYear) {
        this.carYear = carYear;
    }

    public BigDecimal getCarMileage() {
        return carMileage;
    }

    public void setCarMileage(BigDecimal carMileage) {
        this.carMileage = carMileage;
    }

    public Integer getConditionDictId() {
        return conditionDictId;
    }

    public void setConditionDictId(Integer conditionDictId) {
        this.conditionDictId = conditionDictId;
    }

    public Integer getGearboxDictId() {
        return gearboxDictId;
    }

    public void setGearboxDictId(Integer gearboxDictId) {
        this.gearboxDictId = gearboxDictId;
    }

    public Integer getDriveDictId() {
        return driveDictId;
    }

    public void setDriveDictId(Integer driveDictId) {
        this.driveDictId = driveDictId;
    }

    public BigDecimal getCarPrice() {
        return carPrice;
    }

    public void setCarPrice(BigDecimal carPrice) {
        this.carPrice = carPrice;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }

    public String getCarColor() {
        return carColor;
    }

    public void setCarColor(String carColor) {
        this.carColor = carColor;
    }

    public String getCarLicense() {
        return carLicense;
    }

    public void setCarLicense(String carLicense) {
        this.carLicense = carLicense;
    }

    public String getCarDesc() {
        return carDesc;
    }

    public void setCarDesc(String carDesc) {
        this.carDesc = carDesc;
    }

    public String getCarImages() {
        return carImages;
    }

    public void setCarImages(String carImages) {
        this.carImages = carImages;
    }

    public Integer getIsOnSale() {
        return isOnSale;
    }

    public void setIsOnSale(Integer isOnSale) {
        this.isOnSale = isOnSale;
    }

    public Integer getAdminId() {
        return adminId;
    }

    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public CarSeries getSeries() {
        return series;
    }

    public void setSeries(CarSeries series) {
        this.series = series;
    }

    public Dictionary getConditionDict() {
        return conditionDict;
    }

    public void setConditionDict(Dictionary conditionDict) {
        this.conditionDict = conditionDict;
    }

    public Dictionary getGearboxDict() {
        return gearboxDict;
    }

    public void setGearboxDict(Dictionary gearboxDict) {
        this.gearboxDict = gearboxDict;
    }

    public Dictionary getDriveDict() {
        return driveDict;
    }

    public void setDriveDict(Dictionary driveDict) {
        this.driveDict = driveDict;
    }

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public List<String> getImageList() {
        return imageList;
    }

    public void setImageList(List<String> imageList) {
        this.imageList = imageList;
    }
}


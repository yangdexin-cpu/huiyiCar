package com.example.huiyicar.service;

import com.example.huiyicar.entity.CarInfo;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface CarInfoService {
    List<CarInfo> findOnSale();
    CarInfo findById(Integer carId);
    List<CarInfo> findBySeriesId(Integer seriesId);
    List<CarInfo> findByBrandId(Integer brandId);
    PageInfo<CarInfo> search(String keyword, Integer brandId, Integer seriesId, 
                            Double minPrice, Double maxPrice, int pageNum, int pageSize);
    PageInfo<CarInfo> searchForAdmin(String keyword, int pageNum, int pageSize);
    PageInfo<CarInfo> findAll(int pageNum, int pageSize);
    int insert(CarInfo carInfo);
    int update(CarInfo carInfo);
    int deleteById(Integer carId);
}


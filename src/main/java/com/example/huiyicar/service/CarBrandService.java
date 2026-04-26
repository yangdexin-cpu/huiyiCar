package com.example.huiyicar.service;

import com.example.huiyicar.entity.CarBrand;
import java.util.List;

public interface CarBrandService {
    List<CarBrand> findAll();
    List<CarBrand> search(String keyword);
    CarBrand findById(Integer brandId);
    int insert(CarBrand carBrand);
    int update(CarBrand carBrand);
    int deleteById(Integer brandId);
}


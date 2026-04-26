package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.CarBrand;
import com.example.huiyicar.mapper.CarBrandMapper;
import com.example.huiyicar.service.CarBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarBrandServiceImpl implements CarBrandService {
    @Autowired
    private CarBrandMapper carBrandMapper;

    @Override
    public List<CarBrand> findAll() {
        return carBrandMapper.findAll();
    }

    @Override
    public CarBrand findById(Integer brandId) {
        return carBrandMapper.findById(brandId);
    }

    @Override
    public int insert(CarBrand carBrand) {
        return carBrandMapper.insert(carBrand);
    }

    @Override
    public int update(CarBrand carBrand) {
        return carBrandMapper.update(carBrand);
    }

    @Override
    public int deleteById(Integer brandId) {
        return carBrandMapper.deleteById(brandId);
    }

    @Override
    public List<CarBrand> search(String keyword) {
        return carBrandMapper.search(keyword);
    }
}


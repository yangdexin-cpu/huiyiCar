package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.CarSeries;
import com.example.huiyicar.mapper.CarSeriesMapper;
import com.example.huiyicar.service.CarSeriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarSeriesServiceImpl implements CarSeriesService {
    @Autowired
    private CarSeriesMapper carSeriesMapper;

    @Override
    public List<CarSeries> findAll() {
        return carSeriesMapper.findAll();
    }

    @Override
    public List<CarSeries> findByBrandId(Integer brandId) {
        return carSeriesMapper.findByBrandId(brandId);
    }

    @Override
    public CarSeries findById(Integer seriesId) {
        return carSeriesMapper.findById(seriesId);
    }

    @Override
    public int insert(CarSeries carSeries) {
        return carSeriesMapper.insert(carSeries);
    }

    @Override
    public int update(CarSeries carSeries) {
        return carSeriesMapper.update(carSeries);
    }

    @Override
    public int deleteById(Integer seriesId) {
        return carSeriesMapper.deleteById(seriesId);
    }
}


package com.example.huiyicar.service;

import com.example.huiyicar.entity.CarSeries;
import java.util.List;

public interface CarSeriesService {
    List<CarSeries> findAll();
    List<CarSeries> findByBrandId(Integer brandId);
    CarSeries findById(Integer seriesId);
    int insert(CarSeries carSeries);
    int update(CarSeries carSeries);
    int deleteById(Integer seriesId);
}


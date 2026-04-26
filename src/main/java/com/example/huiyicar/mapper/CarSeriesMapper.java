package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.CarSeries;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CarSeriesMapper {
    List<CarSeries> findAll();
    List<CarSeries> findByBrandId(@Param("brandId") Integer brandId);
    CarSeries findById(@Param("seriesId") Integer seriesId);
    int insert(CarSeries carSeries);
    int update(CarSeries carSeries);
    int deleteById(@Param("seriesId") Integer seriesId);
}


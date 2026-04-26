package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.CarBrand;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CarBrandMapper {
    List<CarBrand> findAll();
    List<CarBrand> search(@Param("keyword") String keyword);
    CarBrand findById(@Param("brandId") Integer brandId);
    int insert(CarBrand carBrand);
    int update(CarBrand carBrand);
    int deleteById(@Param("brandId") Integer brandId);
}


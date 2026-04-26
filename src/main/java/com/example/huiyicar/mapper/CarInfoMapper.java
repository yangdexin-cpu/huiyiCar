package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.CarInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CarInfoMapper {
    List<CarInfo> findAll();
    List<CarInfo> findOnSale();
    CarInfo findById(@Param("carId") Integer carId);
    List<CarInfo> findBySeriesId(@Param("seriesId") Integer seriesId);
    List<CarInfo> findByBrandId(@Param("brandId") Integer brandId);
    List<CarInfo> search(@Param("keyword") String keyword, @Param("brandId") Integer brandId, 
                        @Param("seriesId") Integer seriesId, @Param("minPrice") Double minPrice, 
                        @Param("maxPrice") Double maxPrice);
    List<CarInfo> searchAdmin(@Param("keyword") String keyword);
    int insert(CarInfo carInfo);
    int update(CarInfo carInfo);
    int deleteById(@Param("carId") Integer carId);
}


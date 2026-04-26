package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.Compare;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CompareMapper {
    List<Compare> findByUserId(@Param("userId") Integer userId);
    List<Compare> findByGuest();
    Compare findByUserIdAndCarId(@Param("userId") Integer userId, @Param("carId") Integer carId);
    int insert(Compare compare);
    int deleteById(@Param("id") Integer id);
    int deleteByUserIdAndCarId(@Param("userId") Integer userId, @Param("carId") Integer carId);
    int deleteByUserId(@Param("userId") Integer userId);
}


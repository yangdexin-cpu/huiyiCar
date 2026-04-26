package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.History;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HistoryMapper {
    List<History> findByUserId(@Param("userId") Integer userId);
    List<History> findByGuest();
    History findByUserIdAndCarId(@Param("userId") Integer userId, @Param("carId") Integer carId);
    int insert(History history);
    int updateCreatedAt(@Param("id") Integer id);
    int deleteById(@Param("id") Integer id);
    int deleteByUserId(@Param("userId") Integer userId);
    int deleteByUserIdAndCarId(@Param("userId") Integer userId, @Param("carId") Integer carId);
}


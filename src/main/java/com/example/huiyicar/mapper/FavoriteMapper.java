package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.Favorite;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FavoriteMapper {
    List<Favorite> findByUserId(@Param("userId") Integer userId);
    Favorite findByUserIdAndCarId(@Param("userId") Integer userId, @Param("carId") Integer carId);
    List<Favorite> findAll();
    List<Favorite> search(@Param("keyword") String keyword);
    int insert(Favorite favorite);
    int deleteById(@Param("id") Integer id);
    int deleteByUserIdAndCarId(@Param("userId") Integer userId, @Param("carId") Integer carId);
}


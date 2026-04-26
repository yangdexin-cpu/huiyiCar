package com.example.huiyicar.service;

import com.example.huiyicar.entity.Favorite;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface FavoriteService {
    List<Favorite> findByUserId(Integer userId);
    boolean isFavorite(Integer userId, Integer carId);
    int addFavorite(Integer userId, Integer carId);
    int removeFavorite(Integer userId, Integer carId);
    int deleteById(Integer id);
    PageInfo<Favorite> findAll(int pageNum, int pageSize);
    PageInfo<Favorite> search(String keyword, int pageNum, int pageSize);
}


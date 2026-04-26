package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.CarInfo;
import com.example.huiyicar.entity.Favorite;
import com.example.huiyicar.mapper.FavoriteMapper;
import com.example.huiyicar.service.FavoriteService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoriteServiceImpl implements FavoriteService {
    @Autowired
    private FavoriteMapper favoriteMapper;

    @Override
    public List<Favorite> findByUserId(Integer userId) {
        List<Favorite> favorites = favoriteMapper.findByUserId(userId);
        processImageList(favorites);
        return favorites;
    }
    
    private void processImageList(List<Favorite> favorites) {
        for (Favorite favorite : favorites) {
            if (favorite.getCarInfo() != null) {
                CarInfo carInfo = favorite.getCarInfo();
                if (StringUtils.hasText(carInfo.getCarImages())) {
                    List<String> imageList = Arrays.stream(carInfo.getCarImages().split(","))
                            .map(String::trim)
                            .filter(StringUtils::hasText)
                            .collect(Collectors.toList());
                    carInfo.setImageList(imageList);
                } else {
                    carInfo.setImageList(java.util.Collections.emptyList());
                }
            }
        }
    }

    @Override
    public boolean isFavorite(Integer userId, Integer carId) {
        Favorite favorite = favoriteMapper.findByUserIdAndCarId(userId, carId);
        return favorite != null;
    }

    @Override
    public int addFavorite(Integer userId, Integer carId) {
        Favorite exist = favoriteMapper.findByUserIdAndCarId(userId, carId);
        if (exist != null) {
            return 0; // 已收藏
        }
        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setCarId(carId);
        return favoriteMapper.insert(favorite);
    }

    @Override
    public int removeFavorite(Integer userId, Integer carId) {
        return favoriteMapper.deleteByUserIdAndCarId(userId, carId);
    }

    @Override
    public int deleteById(Integer id) {
        return favoriteMapper.deleteById(id);
    }

    @Override
    public PageInfo<Favorite> findAll(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Favorite> list = favoriteMapper.findAll();
        processImageList(list);
        return new PageInfo<>(list);
    }

    @Override
    public PageInfo<Favorite> search(String keyword, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Favorite> list = favoriteMapper.search(keyword);
        processImageList(list);
        return new PageInfo<>(list);
    }
}


package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.CarInfo;
import com.example.huiyicar.entity.Compare;
import com.example.huiyicar.mapper.CompareMapper;
import com.example.huiyicar.service.CompareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CompareServiceImpl implements CompareService {
    @Autowired
    private CompareMapper compareMapper;

    @Override
    public List<Compare> findByUserId(Integer userId) {
        List<Compare> compares = compareMapper.findByUserId(userId);
        processImageList(compares);
        return compares;
    }

    @Override
    public List<Compare> findByGuest() {
        List<Compare> compares = compareMapper.findByGuest();
        processImageList(compares);
        return compares;
    }
    
    private void processImageList(List<Compare> compares) {
        for (Compare compare : compares) {
            if (compare.getCarInfo() != null) {
                CarInfo carInfo = compare.getCarInfo();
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
    public int addCompare(Integer userId, Integer carId) {
        // 先检查是否已存在
        Compare exist = compareMapper.findByUserIdAndCarId(userId, carId);
        if (exist != null) {
            throw new RuntimeException("该车辆已在对比列表中");
        }
        
        // 获取当前用户的对比列表
        List<Compare> list = userId != null ? compareMapper.findByUserId(userId) : compareMapper.findByGuest();
        
        // 限制最多对比5辆车
        if (list.size() >= 5) {
            throw new RuntimeException("最多只能对比5辆车，请先移除部分车辆");
        }
        
        // 先删除可能存在的重复记录（针对游客的情况，因为唯一索引对NULL值处理特殊）
        compareMapper.deleteByUserIdAndCarId(userId, carId);
        
        Compare compare = new Compare();
        compare.setUserId(userId);
        compare.setCarId(carId);
        compare.setSortOrder(list.size());
        int result = compareMapper.insert(compare);
        
        if (result <= 0) {
            throw new RuntimeException("添加失败，请重试");
        }
        
        return result;
    }

    @Override
    public int removeCompare(Integer userId, Integer carId) {
        return compareMapper.deleteByUserIdAndCarId(userId, carId);
    }

    @Override
    public int clearCompare(Integer userId) {
        return compareMapper.deleteByUserId(userId);
    }
}


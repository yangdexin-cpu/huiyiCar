package com.example.huiyicar.service;

import com.example.huiyicar.entity.Compare;
import java.util.List;

public interface CompareService {
    List<Compare> findByUserId(Integer userId);
    List<Compare> findByGuest();
    int addCompare(Integer userId, Integer carId);
    int removeCompare(Integer userId, Integer carId);
    int clearCompare(Integer userId);
}


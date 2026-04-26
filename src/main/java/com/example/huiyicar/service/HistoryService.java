package com.example.huiyicar.service;

import com.example.huiyicar.entity.History;
import java.util.List;

public interface HistoryService {
    List<History> findByUserId(Integer userId);
    List<History> findByGuest();
    void addHistory(Integer userId, Integer carId);
    int deleteById(Integer id);
    int deleteByUserIdAndCarId(Integer userId, Integer carId);
    int clearByUserId(Integer userId);
}


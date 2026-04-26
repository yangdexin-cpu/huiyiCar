package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.CarInfo;
import com.example.huiyicar.entity.History;
import com.example.huiyicar.mapper.HistoryMapper;
import com.example.huiyicar.service.HistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HistoryServiceImpl implements HistoryService {
    @Autowired
    private HistoryMapper historyMapper;

    @Override
    public List<History> findByUserId(Integer userId) {
        List<History> histories = historyMapper.findByUserId(userId);
        processImageList(histories);
        return histories;
    }

    @Override
    public List<History> findByGuest() {
        List<History> histories = historyMapper.findByGuest();
        processImageList(histories);
        return histories;
    }
    
    private void processImageList(List<History> histories) {
        for (History history : histories) {
            if (history.getCarInfo() != null) {
                CarInfo carInfo = history.getCarInfo();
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
    public void addHistory(Integer userId, Integer carId) {
        // 先删除该用户的同一条记录（如果存在），避免重复
        historyMapper.deleteByUserIdAndCarId(userId, carId);
        // 然后插入新记录
        History history = new History();
        history.setUserId(userId);
        history.setCarId(carId);
        historyMapper.insert(history);
    }

    @Override
    public int deleteById(Integer id) {
        return historyMapper.deleteById(id);
    }

    @Override
    public int deleteByUserIdAndCarId(Integer userId, Integer carId) {
        return historyMapper.deleteByUserIdAndCarId(userId, carId);
    }

    @Override
    public int clearByUserId(Integer userId) {
        if (userId != null) {
            return historyMapper.deleteByUserId(userId);
        } else {
            // 对于游客，删除所有 user_id IS NULL 的记录
            List<History> guestHistories = historyMapper.findByGuest();
            int count = 0;
            for (History history : guestHistories) {
                count += historyMapper.deleteById(history.getId());
            }
            return count;
        }
    }
}


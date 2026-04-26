package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.CarInfo;
import com.example.huiyicar.mapper.CarInfoMapper;
import com.example.huiyicar.service.CarInfoService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarInfoServiceImpl implements CarInfoService {
    @Autowired
    private CarInfoMapper carInfoMapper;

    @Override
    public List<CarInfo> findOnSale() {
        List<CarInfo> list = carInfoMapper.findOnSale();
        processImageList(list);
        return list;
    }

    @Override
    public CarInfo findById(Integer carId) {
        CarInfo carInfo = carInfoMapper.findById(carId);
        if (carInfo != null && StringUtils.hasText(carInfo.getCarImages())) {
            List<String> imageList = Arrays.stream(carInfo.getCarImages().split(","))
                    .filter(StringUtils::hasText)
                    .collect(Collectors.toList());
            carInfo.setImageList(imageList);
        }
        return carInfo;
    }

    @Override
    public List<CarInfo> findBySeriesId(Integer seriesId) {
        List<CarInfo> list = carInfoMapper.findBySeriesId(seriesId);
        processImageList(list);
        return list;
    }

    @Override
    public List<CarInfo> findByBrandId(Integer brandId) {
        List<CarInfo> list = carInfoMapper.findByBrandId(brandId);
        processImageList(list);
        return list;
    }

    @Override
    public PageInfo<CarInfo> search(String keyword, Integer brandId, Integer seriesId, 
                                   Double minPrice, Double maxPrice, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<CarInfo> list = carInfoMapper.search(keyword, brandId, seriesId, minPrice, maxPrice);
        processImageList(list);
        return new PageInfo<>(list);
    }

    @Override
    public PageInfo<CarInfo> searchForAdmin(String keyword, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<CarInfo> list = carInfoMapper.searchAdmin(keyword);
        processImageList(list);
        return new PageInfo<>(list);
    }

    @Override
    public PageInfo<CarInfo> findAll(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<CarInfo> list = carInfoMapper.findAll();
        processImageList(list);
        return new PageInfo<>(list);
    }

    @Override
    public int insert(CarInfo carInfo) {
        return carInfoMapper.insert(carInfo);
    }

    @Override
    public int update(CarInfo carInfo) {
        return carInfoMapper.update(carInfo);
    }

    @Override
    public int deleteById(Integer carId) {
        return carInfoMapper.deleteById(carId);
    }

    private void processImageList(List<CarInfo> list) {
        for (CarInfo carInfo : list) {
            if (StringUtils.hasText(carInfo.getCarImages())) {
                List<String> imageList = Arrays.stream(carInfo.getCarImages().split(","))
                        .filter(StringUtils::hasText)
                        .collect(Collectors.toList());
                carInfo.setImageList(imageList);
            }
        }
    }
}


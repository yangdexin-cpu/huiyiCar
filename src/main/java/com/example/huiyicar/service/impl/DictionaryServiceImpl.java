package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.Dictionary;
import com.example.huiyicar.mapper.DictionaryMapper;
import com.example.huiyicar.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DictionaryServiceImpl implements DictionaryService {
    @Autowired
    private DictionaryMapper dictionaryMapper;

    @Override
    public List<Dictionary> findAll() {
        return dictionaryMapper.findAll();
    }

    @Override
    public List<Dictionary> findByType(String type) {
        return dictionaryMapper.findByType(type);
    }

    @Override
    public Dictionary findById(Integer id) {
        return dictionaryMapper.findById(id);
    }

    @Override
    public int insert(Dictionary dictionary) {
        return dictionaryMapper.insert(dictionary);
    }

    @Override
    public int update(Dictionary dictionary) {
        return dictionaryMapper.update(dictionary);
    }

    @Override
    public int deleteById(Integer id) {
        return dictionaryMapper.deleteById(id);
    }
}


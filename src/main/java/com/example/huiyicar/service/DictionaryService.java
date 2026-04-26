package com.example.huiyicar.service;

import com.example.huiyicar.entity.Dictionary;
import java.util.List;

public interface DictionaryService {
    List<Dictionary> findAll();
    List<Dictionary> findByType(String type);
    Dictionary findById(Integer id);
    int insert(Dictionary dictionary);
    int update(Dictionary dictionary);
    int deleteById(Integer id);
}


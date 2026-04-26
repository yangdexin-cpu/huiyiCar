package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.Dictionary;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DictionaryMapper {
    List<Dictionary> findAll();
    List<Dictionary> findByType(@Param("type") String type);
    Dictionary findById(@Param("id") Integer id);
    int insert(Dictionary dictionary);
    int update(Dictionary dictionary);
    int deleteById(@Param("id") Integer id);
}


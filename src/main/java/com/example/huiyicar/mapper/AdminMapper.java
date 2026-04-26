package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AdminMapper {
    Admin findByUsername(@Param("username") String username);
    Admin findById(@Param("id") Integer id);
    List<Admin> findAll();
    List<Admin> search(@Param("keyword") String keyword, @Param("status") Integer status);
    int insert(Admin admin);
    int update(Admin admin);
    int deleteById(@Param("id") Integer id);
}


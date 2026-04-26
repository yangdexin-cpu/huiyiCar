package com.example.huiyicar.mapper;

import com.example.huiyicar.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    User findByPhone(@Param("phone") String phone);
    User findById(@Param("id") Integer id);
    List<User> findAll();
    List<User> search(@Param("keyword") String keyword, @Param("status") Integer status);
    int insert(User user);
    int update(User user);
    int deleteById(@Param("id") Integer id);
}


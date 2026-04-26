package com.example.huiyicar.service;

import com.example.huiyicar.entity.User;
import com.github.pagehelper.PageInfo;

public interface UserService {
    User register(String phone, String password, String nickname);
    User login(String phone, String password);
    User findById(Integer id);
    PageInfo<User> findAll(int pageNum, int pageSize);
    PageInfo<User> search(String keyword, Integer status, int pageNum, int pageSize);
    int update(User user);
    int updateStatus(Integer id, Integer status);
    int deleteById(Integer id);
}


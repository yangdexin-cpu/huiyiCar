package com.example.huiyicar.service;

import com.example.huiyicar.entity.Admin;
import com.github.pagehelper.PageInfo;

public interface AdminService {
    Admin login(String username, String password);
    Admin findById(Integer id);
    PageInfo<Admin> findAll(int pageNum, int pageSize);
    PageInfo<Admin> search(String keyword, Integer status, int pageNum, int pageSize);
    int insert(Admin admin);
    int update(Admin admin);
    int updateStatus(Integer id, Integer status);
    int deleteById(Integer id);
}


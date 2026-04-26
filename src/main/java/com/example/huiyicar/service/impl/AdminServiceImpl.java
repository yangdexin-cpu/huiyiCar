package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.Admin;
import com.example.huiyicar.mapper.AdminMapper;
import com.example.huiyicar.service.AdminService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Admin login(String username, String password) {
        Admin admin = adminMapper.findByUsername(username);
        if (admin == null) {
            throw new RuntimeException("管理员不存在");
        }
        if (admin.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }
        // 双重SHA256加密
        String encryptedPassword = DigestUtils.sha256Hex(DigestUtils.sha256Hex(password));
        if (!encryptedPassword.equals(admin.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        return admin;
    }

    @Override
    public Admin findById(Integer id) {
        return adminMapper.findById(id);
    }

    @Override
    public PageInfo<Admin> findAll(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Admin> list = adminMapper.findAll();
        return new PageInfo<>(list);
    }

    @Override
    public PageInfo<Admin> search(String keyword, Integer status, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Admin> list = adminMapper.search(keyword, status);
        return new PageInfo<>(list);
    }

    @Override
    public int insert(Admin admin) {
        Admin existAdmin = adminMapper.findByUsername(admin.getUsername());
        if (existAdmin != null) {
            throw new RuntimeException("用户名已存在");
        }
        // 双重SHA256加密
        admin.setPassword(DigestUtils.sha256Hex(DigestUtils.sha256Hex(admin.getPassword())));
        admin.setStatus(1);
        return adminMapper.insert(admin);
    }

    @Override
    public int update(Admin admin) {
        if (admin.getPassword() != null && !admin.getPassword().isEmpty()) {
            // 双重SHA256加密
            admin.setPassword(DigestUtils.sha256Hex(DigestUtils.sha256Hex(admin.getPassword())));
        }
        return adminMapper.update(admin);
    }

    @Override
    public int updateStatus(Integer id, Integer status) {
        Admin admin = new Admin();
        admin.setId(id);
        admin.setStatus(status);
        return adminMapper.update(admin);
    }

    @Override
    public int deleteById(Integer id) {
        return adminMapper.deleteById(id);
    }
}


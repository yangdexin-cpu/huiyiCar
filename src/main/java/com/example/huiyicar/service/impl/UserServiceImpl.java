package com.example.huiyicar.service.impl;

import com.example.huiyicar.entity.User;
import com.example.huiyicar.mapper.UserMapper;
import com.example.huiyicar.service.UserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public User register(String phone, String password, String nickname) {
        User existUser = userMapper.findByPhone(phone);
        if (existUser != null) {
            throw new RuntimeException("手机号已注册");
        }
        User user = new User();
        user.setPhone(phone);
        // 双重SHA256加密
        user.setPassword(DigestUtils.sha256Hex(DigestUtils.sha256Hex(password)));
        user.setNickname(nickname);
        user.setStatus(1);
        userMapper.insert(user);
        return user;
    }

    @Override
    public User login(String phone, String password) {
        User user = userMapper.findByPhone(phone);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if (user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }
        // 双重SHA256加密
        String encryptedPassword = DigestUtils.sha256Hex(DigestUtils.sha256Hex(password));
        if (!encryptedPassword.equals(user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        return user;
    }

    @Override
    public User findById(Integer id) {
        return userMapper.findById(id);
    }

    @Override
    public PageInfo<User> findAll(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<User> list = userMapper.findAll();
        return new PageInfo<>(list);
    }

    @Override
    public PageInfo<User> search(String keyword, Integer status, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<User> list = userMapper.search(keyword, status);
        return new PageInfo<>(list);
    }

    @Override
    public int update(User user) {
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            // 双重SHA256加密
            user.setPassword(DigestUtils.sha256Hex(DigestUtils.sha256Hex(user.getPassword())));
        }
        return userMapper.update(user);
    }

    @Override
    public int updateStatus(Integer id, Integer status) {
        User user = new User();
        user.setId(id);
        user.setStatus(status);
        return userMapper.update(user);
    }

    @Override
    public int deleteById(Integer id) {
        return userMapper.deleteById(id);
    }
}


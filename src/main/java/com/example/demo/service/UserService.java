package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // 注册逻辑：接收 username 并存储
    public boolean register(User user) {
        // 1. 检查身份证号是否已存在
        User existUser = userMapper.selectByIdCard(user.getIdCard());
        if (existUser != null) {
            return false;
        }
        // 2. 密码加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // 3. 角色默认值（未传则为学生）
        if (user.getRole() == null || user.getRole().trim().isEmpty()) {
            user.setRole("student");
        }
        // 4. 插入数据库（包含 username 字段）
        return userMapper.insertUser(user) > 0;
    }

    // 登录逻辑不变（仍用身份证号+密码校验）
    public User login(String idCard, String password) {
        User user = userMapper.selectByIdCard(idCard);
        if (user == null) {
            return null;
        }
        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }
    // UserService.java 中新增以下方法
    /**
     * 修改密码逻辑：校验原密码 → 加密新密码 → 更新数据库
     */
    public boolean changePassword(String idCard, String oldPassword, String newPassword) {
        // 1. 查询用户
        User user = userMapper.selectByIdCard(idCard);
        if (user == null) {
            return false; // 用户不存在
        }

        // 2. 校验原密码（BCrypt 加密校验）
        boolean isOldPwdMatch = passwordEncoder.matches(oldPassword, user.getPassword());
        if (!isOldPwdMatch) {
            return false; // 原密码错误
        }

        // 3. 加密新密码
        String encodedNewPassword = passwordEncoder.encode(newPassword);

        // 4. 更新数据库密码
        return userMapper.updatePasswordByIdCard(idCard, encodedNewPassword) > 0;
    }
}
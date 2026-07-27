package com.example.SpringBootDemo.service;

import com.example.SpringBootDemo.common.ErrorCode;
import com.example.SpringBootDemo.dto.UserDTO;
import com.example.SpringBootDemo.entity.User;
import com.example.SpringBootDemo.exception.BusinessException;
import com.example.SpringBootDemo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    public Long register(UserDTO dto) {
        User exist = userMapper.selectByUsername(dto.getUsername());
        if (exist != null) {
            throw new BusinessException(ErrorCode.CONFLICT.getCode(), "用户名已存在");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());

        try {
            userMapper.insert(user);
        } catch (DuplicateKeyException e) {
            throw new BusinessException(ErrorCode.CONFLICT.getCode(), "用户名已存在");
        }
        return user.getId();
    }

    public void login(UserDTO userDTO) {
        User exist = userMapper.selectByUsername(userDTO.getUsername());
        if (exist == null) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED.getCode(), "用户名或密码错误");
        }
        if (!exist.getPassword().equals(userDTO.getPassword())) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED.getCode(), "用户名或密码错误");
        }
    }
}
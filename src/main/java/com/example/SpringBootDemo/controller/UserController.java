package com.example.SpringBootDemo.controller;

import com.example.SpringBootDemo.common.Result;
import com.example.SpringBootDemo.dto.UserDTO;
import com.example.SpringBootDemo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result<Long> register(@Valid @RequestBody UserDTO userDTO) {
        Long userId = userService.register(userDTO);
        return Result.success(userId);
    }

    @PostMapping("/login")
    public Result<String> login(@Valid @RequestBody UserDTO userDTO) {
        String token = userService.login(userDTO);
        return Result.success(token);
    }
}

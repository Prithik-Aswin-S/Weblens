package com.weblens.backend.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.weblens.backend.dto.request.LoginRequest;
import com.weblens.backend.dto.request.RegisterRequest;
import com.weblens.backend.dto.response.AuthResponse;
import com.weblens.backend.dto.response.UserResponse;
import com.weblens.backend.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponse register(@RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
public AuthResponse login(@RequestBody LoginRequest request) {
    return userService.loginUser(request);
}
}
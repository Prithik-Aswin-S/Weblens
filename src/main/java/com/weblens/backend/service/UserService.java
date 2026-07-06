package com.weblens.backend.service;

import com.weblens.backend.dto.request.LoginRequest;
import com.weblens.backend.dto.request.RegisterRequest;
import com.weblens.backend.dto.response.AuthResponse;
import com.weblens.backend.dto.response.UserResponse;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);
    AuthResponse loginUser(LoginRequest request);
}
package com.weblens.backend.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.weblens.backend.dto.request.LoginRequest;
import com.weblens.backend.dto.request.RegisterRequest;
import com.weblens.backend.dto.response.AuthResponse;
import com.weblens.backend.dto.response.UserResponse;
import com.weblens.backend.entity.User;
import com.weblens.backend.repository.UserRepository;
import com.weblens.backend.security.JwtUtil;
import com.weblens.backend.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;
    
    @Override
public UserResponse registerUser(RegisterRequest request) {

    User user = User.builder()
            .name(request.getName())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .role("USER")
            .build();

    User savedUser = userRepository.save(user);

    return UserResponse.builder()
            .id(savedUser.getId())
            .name(savedUser.getName())
            .email(savedUser.getEmail())
            .role(savedUser.getRole())
            .build();
}


    @Override
public AuthResponse loginUser(LoginRequest request) {

    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        throw new RuntimeException("Invalid password");
    }

    String token = jwtUtil.generateToken(user.getEmail());

    return new AuthResponse(token, user.getEmail());
}
}
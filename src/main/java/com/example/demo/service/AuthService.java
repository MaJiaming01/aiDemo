package com.example.demo.service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.entity.User;
import com.example.demo.enums.LoginSource;
import com.example.demo.factory.LoginStrategyFactory;
import com.example.demo.strategy.LoginStrategy;
import com.example.demo.util.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final LoginStrategyFactory loginStrategyFactory;
    private final JwtUtil jwtUtil;

    public AuthService(LoginStrategyFactory loginStrategyFactory, JwtUtil jwtUtil) {
        this.loginStrategyFactory = loginStrategyFactory;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponse login(LoginRequest request) {
        LoginSource source = LoginSource.fromCode(request.getSource());
        LoginStrategy strategy = loginStrategyFactory.getStrategy(source);
        User user = strategy.login(request);
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), source.getCode());
        return new LoginResponse("Bearer", token);
    }
}

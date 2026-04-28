package com.example.demo.strategy;

import com.example.demo.dto.LoginRequest;
import com.example.demo.entity.User;
import com.example.demo.enums.LoginSource;

public interface LoginStrategy {

    LoginSource support();

    User login(LoginRequest request);
}

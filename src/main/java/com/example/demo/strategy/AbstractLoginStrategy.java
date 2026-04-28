package com.example.demo.strategy;

import com.example.demo.dto.LoginRequest;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;

public abstract class AbstractLoginStrategy implements LoginStrategy {

    private final UserService userService;

    protected AbstractLoginStrategy(UserService userService) {
        this.userService = userService;
    }

    @Override
    public User login(LoginRequest request) {
        beforeValidate(request);
        return userService.validateUser(request.getUsername(), request.getPassword());
    }

    protected void beforeValidate(LoginRequest request) {
        // Extension point for source-specific validation.
    }
}

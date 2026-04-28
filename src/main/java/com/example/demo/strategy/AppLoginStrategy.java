package com.example.demo.strategy;

import com.example.demo.enums.LoginSource;
import com.example.demo.dto.LoginRequest;
import com.example.demo.service.UserService;
import org.springframework.stereotype.Component;

import org.springframework.util.StringUtils;

@Component
public class AppLoginStrategy extends AbstractLoginStrategy {

    public AppLoginStrategy(UserService userService) {
        super(userService);
    }

    @Override
    public LoginSource support() {
        return LoginSource.APP;
    }

    @Override
    protected void beforeValidate(LoginRequest request) {
        if (!StringUtils.hasText(request.getDeviceId())) {
            throw new IllegalArgumentException("deviceId is required for app login");
        }
    }
}

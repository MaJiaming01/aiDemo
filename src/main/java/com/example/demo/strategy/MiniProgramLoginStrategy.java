package com.example.demo.strategy;

import com.example.demo.enums.LoginSource;
import com.example.demo.dto.LoginRequest;
import com.example.demo.service.UserService;
import org.springframework.stereotype.Component;

import org.springframework.util.StringUtils;

@Component
public class MiniProgramLoginStrategy extends AbstractLoginStrategy {

    public MiniProgramLoginStrategy(UserService userService) {
        super(userService);
    }

    @Override
    public LoginSource support() {
        return LoginSource.MINI_PROGRAM;
    }

    @Override
    protected void beforeValidate(LoginRequest request) {
        if (!StringUtils.hasText(request.getMiniCode())) {
            throw new IllegalArgumentException("miniCode is required for mini login");
        }
    }
}

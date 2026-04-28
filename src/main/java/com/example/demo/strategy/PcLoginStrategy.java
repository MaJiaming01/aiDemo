package com.example.demo.strategy;

import com.example.demo.enums.LoginSource;
import com.example.demo.service.UserService;
import org.springframework.stereotype.Component;

@Component
public class PcLoginStrategy extends AbstractLoginStrategy {

    public PcLoginStrategy(UserService userService) {
        super(userService);
    }

    @Override
    public LoginSource support() {
        return LoginSource.PC;
    }
}

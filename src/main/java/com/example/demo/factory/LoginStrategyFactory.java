package com.example.demo.factory;

import com.example.demo.enums.LoginSource;
import com.example.demo.strategy.LoginStrategy;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class LoginStrategyFactory {

    private final Map<LoginSource, LoginStrategy> strategyMap = new EnumMap<LoginSource, LoginStrategy>(LoginSource.class);

    public LoginStrategyFactory(List<LoginStrategy> strategies) {
        for (LoginStrategy strategy : strategies) {
            strategyMap.put(strategy.support(), strategy);
        }
    }

    public LoginStrategy getStrategy(LoginSource source) {
        LoginStrategy strategy = strategyMap.get(source);
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported login source: " + source.getCode());
        }
        return strategy;
    }
}

package com.example.demo.controller;

import io.jsonwebtoken.Claims;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @GetMapping("/me")
    public Map<String, Object> me(@RequestAttribute("jwtClaims") Claims claims) {
        Map<String, Object> result = new HashMap<String, Object>();
        result.put("userId", claims.get("uid"));
        result.put("username", claims.getSubject());
        result.put("source", claims.get("source"));
        return result;
    }
}

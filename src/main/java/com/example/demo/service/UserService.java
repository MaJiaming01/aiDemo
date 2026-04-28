package com.example.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public User validateUser(String username, String password) {
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username));
        if (user == null) {
            throw new IllegalArgumentException("Username or password is incorrect");
        }

        boolean success;
        String stored = user.getPassword();
        if (stored != null && stored.startsWith("$2")) {
            success = passwordEncoder.matches(password, stored);
        } else {
            success = stored != null && stored.equals(password);
            if (success) {
                // Seamless migration: plaintext password is replaced by bcrypt hash after first successful login.
                String newHash = passwordEncoder.encode(password);
                userMapper.update(null, new LambdaUpdateWrapper<User>()
                        .eq(User::getId, user.getId())
                        .set(User::getPassword, newHash));
                user.setPassword(newHash);
            }
        }
        if (!success) {
            throw new IllegalArgumentException("Username or password is incorrect");
        }
        return user;
    }
}

package com.example.musicApp.controller;

import com.example.musicApp.entity.UserEntity;
import com.example.musicApp.security.JwtUtil;
import com.example.musicApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public Object register(@RequestBody UserEntity user) {
        UserEntity saved = userService.register(user);
        return Map.of("status","ok","userId", saved.getId());
    }

    @PostMapping("/login")
    public Object login(@RequestBody Map<String,String> body) {
        String email = body.get("email");
        String pass = body.get("password");
        return userService.authenticate(email, pass)
                .map(u -> {
                    var roles = u.getRoles().stream().map(r -> r.getName()).collect(Collectors.toList());
                    var token = jwtUtil.generateToken(u.getEmail(), roles);
                    return Map.of("token", token, "userId", u.getId());
                })
                .orElse(Map.of("error","invalid credentials"));
    }
}

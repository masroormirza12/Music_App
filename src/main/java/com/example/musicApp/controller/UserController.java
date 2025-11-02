package com.example.musicApp.controller;

import com.example.musicApp.entity.UserEntity;
import com.example.musicApp.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/{id}/profile")
    public Optional<UserEntity> profile(@PathVariable Long id) {
        return userRepository.findById(id);
    }
}

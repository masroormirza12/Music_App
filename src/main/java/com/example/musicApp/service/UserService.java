package com.example.musicApp.service;

import com.example.musicApp.entity.Role;
import com.example.musicApp.entity.UserEntity;
import com.example.musicApp.exception.DuplicateEmailException;
import com.example.musicApp.repository.RoleRepository;
import com.example.musicApp.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserEntity register(UserEntity user) {

        if(userRepository.existsByEmail(user.getEmail())){
            throw new DuplicateEmailException("Email already exists: " + user.getEmail());
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_USER")));
        user.getRoles().add(userRole);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public Optional<UserEntity> authenticate(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(u -> passwordEncoder.matches(password, u.getPassword()));
    }
}

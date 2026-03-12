package com.example.loginapp.service;

import java.util.Optional;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.loginapp.dto.LoginRequest;
import com.example.loginapp.dto.RegisterRequest;
import com.example.loginapp.entity.User;
import com.example.loginapp.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username()))
            return "USERNAME_TAKEN";

        User user = new User();
        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setEmail(request.email());
        userRepository.save(user);
        return "REGISTERED";
    }

    // ✅ OLD method kept for backward compatibility
    public boolean validateLogin(LoginRequest request) {
        return findUserForLogin(request) != null;
    }

    // ✅ NEW — returns full User so AuthController can send userId back
    public User findUserForLogin(LoginRequest request) {
        Optional<User> opt = userRepository.findByUsername(request.username());
        if (opt.isEmpty()) return null;
        User user = opt.get();
        return passwordEncoder.matches(request.password(), user.getPassword()) ? user : null;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}

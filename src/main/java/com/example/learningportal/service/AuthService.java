package com.example.learningportal.service;

import com.example.learningportal.config.security.JwtUtil;
import com.example.learningportal.dto.*;
import com.example.learningportal.model.Role;
import com.example.learningportal.model.User;
import com.example.learningportal.repository.UserRepository;

// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;    
    private final PasswordEncoder passwordEncoder;

    public AuthService(PasswordEncoder passwordEncoder ,UserRepository userRepository, JwtUtil jwtUtil) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public String register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(user.getRole()); // Default role
        userRepository.save(user);
        return "User registered successfully!";
    }

    public AuthResponse login(AuthRequest request) {        
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isPresent() && passwordEncoder.matches(request.getPassword(), userOpt.get().getPassword())) {
            String token = jwtUtil.generateToken(userOpt.get().getUsername(), userOpt.get().getRole().name(), userOpt.get().getId(), userOpt.get().getEmail());
            return new AuthResponse(token);
        }
        throw new RuntimeException("Invalid credentials");
    }

    public String updateUserProfile(User user) {
        Optional<User> userOpt = userRepository.findById(user.getId());
        if (userOpt.isPresent()) {
            user.setId(userOpt.get().getId());
            user.setUsername(user.getUsername());
            user.setEmail(user.getEmail());
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userRepository.save(user);
            return "User profile updated successfully!";
        }
        throw new RuntimeException("User not found");
    }
}

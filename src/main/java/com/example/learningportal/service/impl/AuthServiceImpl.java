package com.example.learningportal.service.impl;

import com.example.learningportal.config.security.JwtUtil;
import com.example.learningportal.dto.request.AuthRequestDTO;
import com.example.learningportal.dto.request.RegisterUserDTO;
import com.example.learningportal.dto.response.AuthResponseDTO;
import com.example.learningportal.exception.BadRequestException;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.User;
import com.example.learningportal.repository.UserRepository;
import com.example.learningportal.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// ACTIVITY 1 FIX:
//   1. Login now works and returns a real JWT token
//   2. Password is BCrypt-encoded before saving (was plain text before)
// ACTIVITY 4: Uses constructor injection (@RequiredArgsConstructor) instead of @Autowired
// ACTIVITY 5: @Slf4j for logging
@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // ACTIVITY 1 FIX: was unused
    private final JwtUtil jwtUtil;

    @Override
    public String register(RegisterUserDTO request) {
        log.info("Registering new user with email: {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already in use: " + request.getEmail());
        }

        User user = User.builder()
                .username(request.getName())
                .email(request.getEmail())
                // ACTIVITY 1 FIX: encode password - never save plain text
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);
        log.info("User registered successfully: {}", request.getEmail());
        return "User registered successfully";
    }

    @Override
    public AuthResponseDTO login(AuthRequestDTO request) {
        log.info("Login attempt for email: {}", request.getEmail());

        // ACTIVITY 1 FIX: login was returning null - now fully implemented
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + request.getEmail()));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid password");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name(),
                user.getId(),
                user.getUsername()
        );

        log.info("Login successful for: {}", request.getEmail());
        return new AuthResponseDTO(token, user.getRole().name(), user.getEmail());
    }
}

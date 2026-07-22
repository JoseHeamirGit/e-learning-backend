package com.example.learningportal.service.impl;

import java.util.List;
import java.util.stream.Collectors;



import org.springframework.stereotype.Service;

import com.example.learningportal.dto.response.UserResponseDTO;
import com.example.learningportal.model.Role;
import com.example.learningportal.model.User;
import com.example.learningportal.repository.UserRepository;
import com.example.learningportal.service.UserService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserResponseDTO> getUsersByRole(String role) {        
        List<User> users = userRepository.findByRole(Role.valueOf(role.toUpperCase()));
        return users.stream()
                .map(user -> UserResponseDTO.builder()
                        .id(user.getId())
                        .username(user.getUsername())
                        .email(user.getEmail())
                        .role(user.getRole().name())
                        .build())
                .collect(Collectors.toList());
        
    }
    
}

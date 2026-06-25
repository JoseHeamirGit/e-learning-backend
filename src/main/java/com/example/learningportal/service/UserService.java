package com.example.learningportal.service;

import java.util.List;

import com.example.learningportal.dto.response.UserResponseDTO;

public interface UserService {
    List<UserResponseDTO> getUsersByRole(String role);
}

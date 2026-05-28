package com.example.learningportal.service;

import com.example.learningportal.dto.request.AuthRequestDTO;
import com.example.learningportal.dto.request.RegisterUserDTO;
import com.example.learningportal.dto.response.AuthResponseDTO;

// ACTIVITY 4: Interface-first pattern. Controller depends on this interface, not the impl.
// Benefit: easy to swap implementations (e.g. OAuth, LDAP) without touching the controller.
public interface AuthService {
    String register(RegisterUserDTO user);
    AuthResponseDTO login(AuthRequestDTO request);
}

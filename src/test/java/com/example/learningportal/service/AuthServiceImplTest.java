package com.example.learningportal.service;

import com.example.learningportal.config.security.JwtUtil;
import com.example.learningportal.dto.request.AuthRequestDTO;
import com.example.learningportal.dto.request.RegisterUserDTO;
import com.example.learningportal.dto.response.AuthResponseDTO;
import com.example.learningportal.exception.BadRequestException;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.Role;
import com.example.learningportal.model.User;
import com.example.learningportal.repository.UserRepository;
import com.example.learningportal.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

// ACTIVITY 6: JUnit 5 + Mockito unit tests
// @ExtendWith(MockitoExtension) initialises mocks without loading the Spring context (fast!)
@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    // @Mock creates a fake/stub of the dependency
    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private JwtUtil jwtUtil;

    // @InjectMocks creates the real AuthServiceImpl and injects the mocks above into it
    @InjectMocks private AuthServiceImpl authService;

    private RegisterUserDTO registerDTO;
    private AuthRequestDTO loginDTO;
    private User savedUser;

    @BeforeEach
    void setUp() {
        registerDTO = new RegisterUserDTO();
        registerDTO.setName("Jose");
        registerDTO.setEmail("jose@example.com");
        registerDTO.setPassword("secret123");
        registerDTO.setRole(Role.STUDENT);

        loginDTO = new AuthRequestDTO();
        loginDTO.setEmail("jose@example.com");
        loginDTO.setPassword("secret123");

        savedUser = User.builder()
                .id(1L)
                .username("Jose")
                .email("jose@example.com")
                .password("$2a$10$encodedHash")
                .role(Role.STUDENT)
                .build();
    }

    @Test
    @DisplayName("Register: should save user when email is new")
    void register_success() {
        // Arrange: email does not exist
        when(userRepository.existsByEmail("jose@example.com")).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("$2a$10$encodedHash");

        // Act
        String result = authService.register(registerDTO);

        // Assert
        assertThat(result).isEqualTo("User registered successfully");
        // Verify that save() was called exactly once
        verify(userRepository, times(1)).save(any(User.class));
        // Verify password was encoded (never saved as plain text)
        verify(passwordEncoder, times(1)).encode("secret123");
    }

    @Test
    @DisplayName("Register: should throw BadRequestException when email already exists")
    void register_emailAlreadyExists_throwsBadRequest() {
        // Arrange: email already in database
        when(userRepository.existsByEmail("jose@example.com")).thenReturn(true);

        // Act + Assert: expect BadRequestException
        assertThatThrownBy(() -> authService.register(registerDTO))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("Email already in use");

        // Verify save was never called
        verify(userRepository, never()).save(any());
    }

    @Test
    @DisplayName("Login: should return JWT token on valid credentials")
    void login_success() {
        // Arrange
        when(userRepository.findByEmail("jose@example.com")).thenReturn(Optional.of(savedUser));
        when(passwordEncoder.matches("secret123", "$2a$10$encodedHash")).thenReturn(true);
        when(jwtUtil.generateToken(anyString(), anyString(), anyLong(), anyString()))
                .thenReturn("mocked.jwt.token");

        // Act
        AuthResponseDTO response = authService.login(loginDTO);

        // Assert
        assertThat(response.getToken()).isEqualTo("mocked.jwt.token");
        assertThat(response.getRole()).isEqualTo("STUDENT");
        assertThat(response.getEmail()).isEqualTo("jose@example.com");
    }

    @Test
    @DisplayName("Login: should throw ResourceNotFoundException for unknown email")
    void login_userNotFound_throwsNotFound() {
        when(userRepository.findByEmail("jose@example.com")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authService.login(loginDTO))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("User not found");
    }

    @Test
    @DisplayName("Login: should throw BadRequestException for wrong password")
    void login_wrongPassword_throwsBadRequest() {
        when(userRepository.findByEmail("jose@example.com")).thenReturn(Optional.of(savedUser));
        when(passwordEncoder.matches("secret123", "$2a$10$encodedHash")).thenReturn(false);

        assertThatThrownBy(() -> authService.login(loginDTO))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("Invalid password");
    }
}

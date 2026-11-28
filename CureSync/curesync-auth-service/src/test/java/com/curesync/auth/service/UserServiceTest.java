package com.curesync.auth.service;

import com.curesync.auth.dto.*;
import com.curesync.auth.entity.Role;
import com.curesync.auth.entity.User;
import com.curesync.auth.exception.InvalidCredentialsException;
import com.curesync.auth.exception.UserAlreadyExistsException;
import com.curesync.auth.repository.UserRepository;
import com.curesync.auth.security.JwtTokenProvider;
import com.curesync.auth.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit Tests for UserService (Positive & Negative Test Cases)
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtTokenProvider tokenProvider;

    @InjectMocks
    private UserServiceImpl userService;

    private RegisterRequest registerRequest;
    private User user;

    @BeforeEach
    void setUp() {
        registerRequest = RegisterRequest.builder()
                .name("John Doe")
                .email("john@example.com")
                .password("password123")
                .role(Role.PATIENT)
                .build();

        user = User.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .password("encoded_pass")
                .role(Role.PATIENT)
                .build();
    }

    // 1. POSITIVE TEST: Register a new user successfully
    @Test
    void register_Success_PositiveTest() {
        when(userRepository.existsByEmail("john@example.com")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("encoded_pass");
        when(userRepository.save(any(User.class))).thenReturn(user);
        when(tokenProvider.generateToken(anyString(), any(), anyLong())).thenReturn("mock.jwt.token");

        AuthResponse response = userService.register(registerRequest);

        assertNotNull(response);
        assertEquals("mock.jwt.token", response.getToken());
        assertEquals("john@example.com", response.getEmail());
        assertEquals(Role.PATIENT, response.getRole());
    }

    // 2. NEGATIVE TEST: Duplicate email throws UserAlreadyExistsException
    @Test
    void register_DuplicateEmail_NegativeTest() {
        when(userRepository.existsByEmail("john@example.com")).thenReturn(true);

        assertThrows(UserAlreadyExistsException.class, () -> userService.register(registerRequest));
        verify(userRepository, never()).save(any());
    }

    // 3. POSITIVE TEST: Login with valid credentials
    @Test
    void login_Success_PositiveTest() {
        LoginRequest loginRequest = LoginRequest.builder()
                .email("john@example.com")
                .password("password123")
                .build();

        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password123", "encoded_pass")).thenReturn(true);
        when(tokenProvider.generateToken(anyString(), any(), anyLong())).thenReturn("mock.jwt.token");

        AuthResponse response = userService.login(loginRequest);

        assertNotNull(response);
        assertEquals("mock.jwt.token", response.getToken());
    }

    // 4. NEGATIVE TEST: Login with wrong password throws InvalidCredentialsException
    @Test
    void login_WrongPassword_NegativeTest() {
        LoginRequest loginRequest = LoginRequest.builder()
                .email("john@example.com")
                .password("wrong_password")
                .build();

        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong_password", "encoded_pass")).thenReturn(false);

        assertThrows(InvalidCredentialsException.class, () -> userService.login(loginRequest));
    }

    // 5. POSITIVE TEST: Validate JWT token
    @Test
    void validateToken_ValidToken_PositiveTest() {
        when(tokenProvider.validateToken("valid.token")).thenReturn(true);
        when(tokenProvider.getEmailFromToken("valid.token")).thenReturn("john@example.com");
        when(tokenProvider.getRoleFromToken("valid.token")).thenReturn("PATIENT");
        when(tokenProvider.getUserIdFromToken("valid.token")).thenReturn(1L);

        TokenValidateResponse response = userService.validateToken("Bearer valid.token");

        assertTrue(response.isValid());
        assertEquals("john@example.com", response.getEmail());
    }
}

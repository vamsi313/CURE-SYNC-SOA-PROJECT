package com.curesync.auth.service;

import com.curesync.auth.dto.*;

public interface UserService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    TokenValidateResponse validateToken(String token);
    UserDto getUserByEmail(String email);
}

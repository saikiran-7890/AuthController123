package com.kiran.www.user.services;

import com.kiran.www.user.dto.AuthRequest;
import com.kiran.www.user.dto.AuthResponse;

import java.util.List;

public interface AuthService {

    AuthResponse create(AuthRequest request);
    AuthResponse getById(Long userId);
    AuthResponse getByUsername(String username);
    boolean checkUserStatus(String username);
    List<AuthResponse> getAll();
    String deleteUser(Long userId);
}
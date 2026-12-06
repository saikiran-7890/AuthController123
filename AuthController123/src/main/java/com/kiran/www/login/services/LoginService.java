package com.kiran.www.login.services;

import com.kiran.www.login.dto.LoginRequest;
import com.kiran.www.login.dto.LoginResponse;
import com.kiran.www.user.dto.AuthRequest;

import java.util.List;

public interface LoginService {

    LoginResponse create(AuthRequest request);
    LoginResponse getById(Long loginId);
    String login(LoginRequest request);
    List<LoginResponse> getAll();
}

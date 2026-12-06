package com.kiran.www.register.services;

import com.kiran.www.register.dto.RegisterRequest;
import com.kiran.www.register.dto.RegisterResponse;

import java.util.List;

public interface RegisterService {

    RegisterResponse create(RegisterRequest request);
    List<RegisterResponse> getAll();
}

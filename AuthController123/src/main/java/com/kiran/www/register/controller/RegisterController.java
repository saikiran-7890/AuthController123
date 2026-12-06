package com.kiran.www.register.controller;


import com.kiran.www.register.dto.RegisterRequest;
import com.kiran.www.register.dto.RegisterResponse;
import com.kiran.www.register.services.RegisterService;
import com.kiran.www.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/register")
@RequiredArgsConstructor
public class RegisterController {

    private final RegisterService registerService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<RegisterResponse>> create(@Valid @RequestBody RegisterRequest request){
        RegisterResponse response = registerService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(" Registered successfully ", response));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<RegisterResponse>>> getAll(){
        List<RegisterResponse> logins = registerService.getAll();
        return ResponseEntity.ok(ApiResponse.success(" Register fetched successfully ", logins));

    }
}

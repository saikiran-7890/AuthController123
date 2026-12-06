package com.kiran.www.login.controller;


import com.kiran.www.login.dto.LoginRequest;
import com.kiran.www.login.dto.LoginResponse;
import com.kiran.www.login.services.LoginService;
import com.kiran.www.responses.ApiResponse;
import com.kiran.www.user.dto.AuthRequest;
import jakarta.validation.Valid;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SuppressWarnings("unused")
@Builder
@RestController
@RequestMapping("/api/logins")
@RequiredArgsConstructor
@Validated
public class LoginController {

    private final LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Login", loginService.login(request)));
    }

    @GetMapping("/{loginId}")
    public ResponseEntity<ApiResponse<LoginResponse>> getById(@PathVariable Long loginId){

        return ResponseEntity.ok(ApiResponse.success(
                            " Login fetched successfully", loginService.getById(loginId)));

    }
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<LoginResponse>>> getAll(){
        List<LoginResponse> logins = loginService.getAll();
        return ResponseEntity.ok(ApiResponse.success("Logins fetched successfully", logins));

    }
}

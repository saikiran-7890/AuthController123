package com.kiran.www.user.controller;

import com.kiran.www.responses.ApiResponse;
import com.kiran.www.user.dto.AuthRequest;
import com.kiran.www.user.dto.AuthResponse;
import com.kiran.www.user.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SuppressWarnings("unused")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {

    private final AuthService authService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<AuthResponse>> create(@Valid @RequestBody AuthRequest request) {
        AuthResponse response = authService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(" User registered successfully", response));
    }

    @GetMapping("/status/{username}")
    public ResponseEntity<ApiResponse<Boolean>> checkUserStatus(@PathVariable String username) {
        boolean isActive = authService.checkUserStatus(username);
        String message = isActive ? "User is ACTIVE" : "User is INACTIVE";
        return ResponseEntity.ok(ApiResponse.success(message, isActive));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<AuthResponse>> getByUsername(@RequestParam String username) {
        return ResponseEntity.ok(
                ApiResponse.success("User fetched successfully", authService.getByUsername(username)));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<AuthResponse>> getById(@PathVariable Long userId) {
        return ResponseEntity.ok(
                ApiResponse.success("User fetched successfully", authService.getById(userId)));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<AuthResponse>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success("Users fetched successfully", authService.getAll()));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Long>> deleteUser(@PathVariable Long userId) {
        String userName = authService.deleteUser(userId);
        return ResponseEntity.ok(
                ApiResponse.success("User '" + userName + "' deleted successfully", userId));
    }
}
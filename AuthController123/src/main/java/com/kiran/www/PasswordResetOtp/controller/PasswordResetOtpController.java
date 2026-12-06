package com.kiran.www.PasswordResetOtp.controller;

import com.kiran.www.PasswordResetOtp.dto.ForgotPasswordRequest;
import com.kiran.www.PasswordResetOtp.dto.PasswordResetOtpResponse;
import com.kiran.www.PasswordResetOtp.dto.ResetPasswordRequest;
import com.kiran.www.PasswordResetOtp.services.PasswordResetOtpService;
import com.kiran.www.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SuppressWarnings("unused")
@RestController
@RequestMapping("/forgetpassword")
@RequiredArgsConstructor
public class PasswordResetOtpController {

    private final PasswordResetOtpService passwordResetOtpService;


    @PostMapping("/sendOtp")
    public ResponseEntity<ApiResponse<PasswordResetOtpResponse>> sendOtp(@Valid @RequestBody ForgotPasswordRequest request){
        PasswordResetOtpResponse response =  passwordResetOtpService.requestOtp(request);
        return ResponseEntity.ok(ApiResponse.success(" OTP sent. It expires in 45 seconds", null));
    }

    @PostMapping("/verifyOtp")
    public ResponseEntity<ApiResponse<PasswordResetOtpResponse>> verifyOtp(@Valid @RequestBody
                                                                               ResetPasswordRequest request ){
       PasswordResetOtpResponse response =  passwordResetOtpService.verifyOtp(request);
        return ResponseEntity.ok(ApiResponse.success(" OTP verified successfully", response));

    }

    @GetMapping("/verify/{email}")
    public ResponseEntity<ApiResponse<PasswordResetOtpResponse>> verifyEmail(@PathVariable String email){

        PasswordResetOtpResponse response = passwordResetOtpService.verifyEmail(email);
        return ResponseEntity.ok(ApiResponse.success(" Email is registered", response));

    }
}

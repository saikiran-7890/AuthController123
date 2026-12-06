package com.kiran.www.PasswordResetOtp.services;

import com.kiran.www.PasswordResetOtp.dto.ForgotPasswordRequest;
import com.kiran.www.PasswordResetOtp.dto.PasswordResetOtpResponse;
import com.kiran.www.PasswordResetOtp.dto.ResetPasswordRequest;

public interface PasswordResetOtpService {

    PasswordResetOtpResponse verifyEmail(String email);
    PasswordResetOtpResponse requestOtp(ForgotPasswordRequest request);
    PasswordResetOtpResponse verifyOtp(ResetPasswordRequest request);
}

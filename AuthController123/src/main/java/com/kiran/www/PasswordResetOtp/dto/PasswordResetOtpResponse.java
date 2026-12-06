package com.kiran.www.PasswordResetOtp.dto;

import java.time.LocalDateTime;

public record PasswordResetOtpResponse(


        Long forgotPasswordId,
        String email,
        String message,
        LocalDateTime otpExpiryTime

) {

}

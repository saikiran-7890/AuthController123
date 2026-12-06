package com.kiran.www.homepage.userprofile.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VerifyContactRequest {

    @Email(message = " '@' Should mandatory")
    private String email;

    private String mobile;

    @NotBlank(message = " OTP is required")
    private String otp;
}

package com.kiran.www.homepage.userprofile.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChangeMobileRequest {

    @NotBlank
    @Pattern(regexp = "^[6-9]\\d{9}$", message = " Invalid mobile number mobile Should 10-Digits mandatory")
    private String newMobileNumber;;

    private String Otp;
}

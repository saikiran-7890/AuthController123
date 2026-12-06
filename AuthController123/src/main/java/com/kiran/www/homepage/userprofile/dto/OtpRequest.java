package com.kiran.www.homepage.userprofile.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OtpRequest {

    @NotBlank(message = "identifier is required")
    private String identifier;
}

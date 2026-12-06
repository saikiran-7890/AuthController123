package com.kiran.www.homepage.userprofile.dto;

import com.kiran.www.homepage.userprofile.enums.ContactType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChangeContactRequest {


    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    private String newEmail;

    //@NotBlank(message = "MobileNumber is required")
    @Pattern(regexp = "^[6-9]\\d{9}$",
            message = "Invalid mobile number. Mobile number must be 10 digits and start with 6-9")
    private String newMobileNumber;

}

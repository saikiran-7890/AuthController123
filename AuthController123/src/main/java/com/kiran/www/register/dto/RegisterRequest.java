package com.kiran.www.register.dto;

import com.kiran.www.register.enums.RegisterStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {


    private String firstName;
    private String lastName;

    @Email(message = "'@' is mandatory")
    private String email;

    @Pattern(regexp = "^[a-zA-Z0-9_]+$",
            message = "Username can contain only letters, numbers and underscore")
    private String userName;

    private String password;

}

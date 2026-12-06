package com.kiran.www.user.dto;



import com.kiran.www.login.enums.LoginStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequest {

    @NotBlank(message = "Username is required")
    @Pattern(regexp = "^[a-zA-Z0-9._-]+$",
            message = "Username can contain only letters, numbers, dot, underscore and hyphen")
    private String username;


    @NotBlank(message = "Email is required ")
    @Email(message = "Enter a valid email ")
    private String email;

    @ToString.Exclude
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64, message = "Password must be 8 to 64 characters")
    private String password;

    private LoginStatus loginStatus;

}

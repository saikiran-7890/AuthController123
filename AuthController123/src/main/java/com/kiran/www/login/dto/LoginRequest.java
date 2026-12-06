package com.kiran.www.login.dto;

import com.kiran.www.login.enums.LoginStatus;
import com.kiran.www.user.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {


    private String username;
    private String password;
    private UserStatus loginStatus;
}

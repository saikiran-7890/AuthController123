package com.kiran.www.user.dto;


import com.kiran.www.user.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private Long userId;
    private String  UserName;
    private UserStatus userStatus;
    
}

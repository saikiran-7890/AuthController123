package com.kiran.www.register.dto;

import com.kiran.www.register.enums.RegisterStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterResponse {

    private Long registerId;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private RegisterStatus registerStatus;


}

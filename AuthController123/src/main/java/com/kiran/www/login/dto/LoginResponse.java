
package com.kiran.www.login.dto;

import com.kiran.www.login.enums.LoginStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private Long loginId;
    private String user;
    private LoginStatus loginStatus;
}

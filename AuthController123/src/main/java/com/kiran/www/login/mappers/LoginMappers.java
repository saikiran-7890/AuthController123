
package com.kiran.www.login.mappers;

import com.kiran.www.login.dto.LoginResponse;
import com.kiran.www.login.entity.Login;
import org.springframework.stereotype.Component;

@Component
public class LoginMappers {

    public LoginResponse response(Login login) {

        return LoginResponse.builder()
                .loginId(login.getLoginId())
                .user(login.getUser().getUserName())
                .loginStatus(login.getLoginStatus())
                .build();
    }
}

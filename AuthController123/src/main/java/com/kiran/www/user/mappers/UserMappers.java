package com.kiran.www.user.mappers;

import com.kiran.www.user.dto.AuthRequest;
import com.kiran.www.user.dto.AuthResponse;
import com.kiran.www.user.entity.User;
import com.kiran.www.user.enums.UserStatus;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

@Component
public class UserMappers {

    public User request(AuthRequest request, @Nullable String encode) {
        User user = new User();
        user.setUserName(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(encode);
        user.setUserStatus(UserStatus.ACTIVE);  
        return user;
    }

    public AuthResponse response(User user) {
        AuthResponse r = new AuthResponse();
        r.setUserId(user.getUserId());
        r.setUserName(user.getUserName());
        r.setUserStatus(user.getUserStatus());
        return r;
    }
}

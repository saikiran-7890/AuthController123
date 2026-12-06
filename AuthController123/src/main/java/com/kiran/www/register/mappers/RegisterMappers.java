package com.kiran.www.register.mappers;

import com.kiran.www.register.dto.RegisterRequest;
import com.kiran.www.register.dto.RegisterResponse;
import com.kiran.www.register.entity.Register;
import com.kiran.www.register.enums.RegisterStatus;
import lombok.Builder;
import org.springframework.stereotype.Component;

@Builder
@Component
public class RegisterMappers {

    public Register request(RegisterRequest r) {
        return Register.builder()
                .firstName(r.getFirstName())
                .lastName(r.getLastName())
                .userName(r.getUserName())
                .email(r.getEmail())
                .registerStatus(RegisterStatus.SUCCESSFULLY_REGISTER)
                .build();
    }

    public RegisterResponse response(Register r) {
        return RegisterResponse.builder()
                .registerId(r.getRegisterId())
                .firstName(r.getFirstName())
                .lastName(r.getLastName())
                .userName(r.getUserName())
                .email(r.getEmail())
                .registerStatus(r.getRegisterStatus())
                .build();
    }
}

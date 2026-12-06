package com.kiran.www.register.services;

import com.kiran.www.login.enums.LoginStatus;
import com.kiran.www.register.dto.RegisterRequest;
import com.kiran.www.register.dto.RegisterResponse;
import com.kiran.www.register.entity.Register;
import com.kiran.www.register.mappers.RegisterMappers;
import com.kiran.www.register.repositorys.RegisterRepository;
import com.kiran.www.user.dto.AuthRequest;
import com.kiran.www.user.exceptions.DuplicateRecordException;
import com.kiran.www.user.services.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService{

    private final RegisterRepository registerRepository;
    private final RegisterMappers registerMappers;
    private final AuthService authService;

    @Override
    @Transactional
    public RegisterResponse create(RegisterRequest request){

        if (registerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateRecordException(" Email already registered ");
        }
        AuthRequest authRequest = new AuthRequest();
        authRequest.setUsername(request.getUserName());
        authRequest.setPassword(request.getPassword());
        authRequest.setEmail(request.getEmail());
        authRequest.setLoginStatus(LoginStatus.ACTIVE);
        authService.create(authRequest);

        Register saved = registerRepository.save(registerMappers.request(request));
        return registerMappers.response(saved);

    }

    @Override
    @Transactional
    public List<RegisterResponse> getAll(){
        return registerRepository.findAll().stream().map(registerMappers::response)
                .toList();

    }


}


package com.kiran.www.login.services;

import com.kiran.www.login.dto.LoginRequest;
import com.kiran.www.login.dto.LoginResponse;
import com.kiran.www.login.entity.Login;
import com.kiran.www.login.enums.LoginStatus;
import com.kiran.www.login.exceptions.LoginCredentialsNotFoundException;
import com.kiran.www.login.mappers.LoginMappers;
import com.kiran.www.login.repository.LoginRepository;
import com.kiran.www.user.dto.AuthRequest;
import com.kiran.www.user.entity.User;
import com.kiran.www.user.enums.UserStatus;
import com.kiran.www.user.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final UserRepository userRepository;
    private final LoginRepository loginRepository;
    private final PasswordEncoder passwordEncoder;
    private final LoginMappers loginMappers;

    @Override
    @Transactional
    public LoginResponse create(AuthRequest request) {

        User user = userRepository.findByEmail(request.getEmail().trim())
                .orElseThrow(() -> new LoginCredentialsNotFoundException("User not found"));

        if (user.getUserStatus() != UserStatus.ACTIVE) {
            throw new BadCredentialsException("User account is inactive");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        if (loginRepository.existsByUserAndLoginStatus(user, LoginStatus.ACTIVE)) {
            throw new BadCredentialsException(" User already logged in");
        }

        Login login = new Login();
        login.setUser(user);
        login.setLoginStatus(LoginStatus.ACTIVE);

        Login saved = loginRepository.save(login);
        return loginMappers.response(saved);
    }

    @Override
    @Transactional
    public String login(LoginRequest request){
        User user = userRepository.findByUserName(request.getUsername())
                .orElseThrow(() -> new LoginCredentialsNotFoundException(" Username not match"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new LoginCredentialsNotFoundException("Password not match");
        }
        return "Login-Successful";
    }


    @Override
    @Transactional
    public LoginResponse getById(Long loginId) {

        Login login = loginRepository.findById(loginId)
                .orElseThrow(() ->
                        new LoginCredentialsNotFoundException(" Login details not found with ID: " + loginId));

        return loginMappers.response(login);
    }

    @Override
    @Transactional
    public List<LoginResponse> getAll() {

        return loginRepository.findAll()
                .stream()
                .map(loginMappers::response)
                .toList();
    }
}

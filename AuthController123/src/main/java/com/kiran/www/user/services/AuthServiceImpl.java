package com.kiran.www.user.services;

import com.kiran.www.login.entity.Login;
import com.kiran.www.login.enums.LoginStatus;
import com.kiran.www.login.repository.LoginRepository;
import com.kiran.www.user.dto.AuthRequest;
import com.kiran.www.user.dto.AuthResponse;
import com.kiran.www.user.entity.User;
import com.kiran.www.user.enums.UserStatus;
import com.kiran.www.user.exceptions.DuplicateRecordException;
import com.kiran.www.user.exceptions.UserNotFoundException;
import com.kiran.www.user.mappers.UserMappers;
import com.kiran.www.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final LoginRepository loginRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMappers userMappers;

    @Override
    @Transactional
    public AuthResponse create(AuthRequest request) {
        if (userRepository.existsByUserName(request.getUsername())) {
            throw new DuplicateRecordException(request.getUsername());
        }

        User user = userMappers.request(request, passwordEncoder.encode(request.getPassword()));
        User savedUser = userRepository.save(user);

        Login login = new Login();
        login.setUser(savedUser);
        login.setPassword(savedUser.getPassword());
        login.setLoginStatus(LoginStatus.INACTIVE);
        loginRepository.save(login);

        return userMappers.response(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponse getById(Long userId) {
        return userMappers.response(findOrThrow(userId));
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponse getByUsername(String username) {
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new UserNotFoundException(" User not found: " + username));
        return userMappers.response(user);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean checkUserStatus(String username) {
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new UserNotFoundException(" User not found"));
        return user.getUserStatus() == UserStatus.ACTIVE;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuthResponse> getAll() {
        return userRepository.findAll().stream().map(userMappers::response)
                .toList();
    }

    @Override
    @Transactional
    public String deleteUser(Long userId) {
        User user = findOrThrow(userId);
        String userName = user.getUserName();
        userRepository.delete(user);
        return userName;
    }

    private User findOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + userId));
    }
}
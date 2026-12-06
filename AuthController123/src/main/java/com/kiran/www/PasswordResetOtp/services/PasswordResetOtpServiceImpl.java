package com.kiran.www.PasswordResetOtp.services;

import com.kiran.www.PasswordResetOtp.dto.ForgotPasswordRequest;
import com.kiran.www.PasswordResetOtp.dto.PasswordResetOtpResponse;
import com.kiran.www.PasswordResetOtp.dto.ResetPasswordRequest;
import com.kiran.www.PasswordResetOtp.entity.PasswordResetOtp;
import com.kiran.www.PasswordResetOtp.exceptions.InvalidEmailException;
import com.kiran.www.PasswordResetOtp.exceptions.InvalidOtpException;
import com.kiran.www.PasswordResetOtp.exceptions.OtpExpireException;
import com.kiran.www.PasswordResetOtp.repository.PasswordResetOtpRepository;
import com.kiran.www.register.entity.Register;
import com.kiran.www.register.repositorys.RegisterRepository;
import com.kiran.www.user.entity.User;
import com.kiran.www.user.exceptions.ResourceNotFoundException;
import com.kiran.www.user.exceptions.UserNotFoundException;
import com.kiran.www.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class PasswordResetOtpServiceImpl implements PasswordResetOtpService {

    private final SecureRandom secureRandom = new SecureRandom();
    private final PasswordResetOtpRepository passwordResetOtpRepository;
    private final RegisterRepository registerRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JavaMailSender javaMailSender;

    // OTP is valid for 5 minutes
    private static final int OTP_EXPIRY_MINUTES = 5;

    @Override
    @Transactional
    public PasswordResetOtpResponse requestOtp(ForgotPasswordRequest request) {
        Register registered = registerRepository.findByEmailIgnoreCase(request.email().trim())
                .orElseThrow(() -> new InvalidEmailException("Invalid email"));

        String email = registered.getEmail();


        String otp = String.format("%06d", secureRandom.nextInt(1_000_000));

        PasswordResetOtp entity = new   PasswordResetOtp();
        Long userId = userRepository.findByEmail(email).map(User::getUserId)
                .orElseThrow(() ->new UserNotFoundException(" User not found"));entity.setUserId(userId);
        entity.setOtpHash(passwordEncoder.encode(otp));
        entity.setExpiresAt(LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES));
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUsed(false);
        PasswordResetOtp saved = passwordResetOtpRepository.save(entity);

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(email);
        mail.setSubject(" Your password reset OTP ");
        mail.setText(" Your OTP is " + otp + ". It is valid for " + OTP_EXPIRY_MINUTES + " minutes.");

        log.debug("DEV ONLY - OTP for {} is {}", email, otp);

        try {
            javaMailSender.send(mail);
        } catch (Exception e) {
            log.error("Mail failed for {}: {}", email, e.toString());
        }

        // Records have no setters or no-arg constructor: build with the canonical constructor
        return new PasswordResetOtpResponse(saved.getId(),
                email, " OTP sent to your registered email", saved.getExpiresAt()
        );
    }

    @Override
    @Transactional
    public PasswordResetOtpResponse verifyOtp(ResetPasswordRequest request) {

        if (request.otp() == null || request.otp().isBlank()) {
            throw new InvalidOtpException(" OTP is required");
        }

        Register registered = registerRepository.findByEmailIgnoreCase(request.email().trim())
                .orElseThrow(() -> new InvalidEmailException(" Invalid email"));
        String email = registered.getEmail();

        User user = userRepository.findByEmail(email).orElseThrow(()
                        ->new ResourceNotFoundException(" User not found"));

        PasswordResetOtp otpEntity = passwordResetOtpRepository.findTopByUserIdOrderByCreatedAtDesc(user.getUserId()).orElseThrow(()->
                                    new ResourceNotFoundException(" No OTP request found"));

        if (LocalDateTime.now().isAfter(otpEntity.getExpiresAt())) {
            passwordResetOtpRepository.delete(otpEntity);
            throw new OtpExpireException(" OTP has expired, please request a new one");
        }

        if (!passwordEncoder.matches(request.otp().trim(), otpEntity.getOtpHash())) {
            throw new InvalidOtpException("Invalid OTP");
        }

       // otpEntity.(true);
        passwordResetOtpRepository.save(otpEntity);
        return new PasswordResetOtpResponse(otpEntity.getId(),email, " " +
                      " OTP verified successfully", otpEntity.getExpiresAt()
        );
    }

    @Override
    @Transactional
    public PasswordResetOtpResponse verifyEmail(String email) {
        Register registered = registerRepository.findByEmailIgnoreCase(email.trim())
                .orElseThrow(() -> new InvalidEmailException(" Email is not registered"));
        return new PasswordResetOtpResponse(null, registered.getEmail(),
                " Email is registered", null
        );
    }
}

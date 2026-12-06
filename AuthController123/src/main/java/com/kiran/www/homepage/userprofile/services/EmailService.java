package com.kiran.www.homepage.userprofile.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${spring.mail.password}")
    private String mailPassword;

    @jakarta.annotation.PostConstruct
    void check() {
        System.out.println("MAIL USER = " + fromEmail);
        System.out.println("MAIL PASSWORD LENGTH = " + mailPassword.length());
    }

    public void sendOtp(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Your Login OTP");
        message.setText("Your OTP is " + otp + ". It is valid for 5 minutes.");
        mailSender.send(message);
    }
}

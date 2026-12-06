package com.kiran.www.user.sheduler;

import com.kiran.www.PasswordResetOtp.repository.PasswordResetOtpRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class OtpCleanupScheduler {

    private final PasswordResetOtpRepository forgotPasswordRepository;

    @Scheduled(fixedRate = 60_000)
    public void deleteExpiredOtp() {
        log.info("Cleanup job running at {}", LocalDateTime.now());
        int deleted = Integer.parseInt(forgotPasswordRepository .deleteExpiredOtp(LocalDateTime.now()));
        if (deleted > 0) {
            log.info("Deleted {} expired OTP(s)", deleted);
        }
    }

}

package com.divinespark.service;

import com.divinespark.entity.enums.OtpPurpose;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log =
            LoggerFactory.getLogger(EmailService.class);

    public void sendOtpEmail(String email, String otp, OtpPurpose purpose) {
        log.info("EMAIL DISABLED (DEV MODE) - OTP: {} for {}", otp, email);
    }

    public void sendBookingCancelledEmail(
            String toEmail,
            String sessionTitle,
            String startTime) {

        log.info("EMAIL DISABLED (DEV MODE) - booking cancel email to {}", toEmail);
    }
}
package com.smarttasker.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OTPService {

    private static class OTPData {
        private final String otp;
        private final LocalDateTime expiryTime;

        public OTPData(String otp, LocalDateTime expiryTime) {
            this.otp = otp;
            this.expiryTime = expiryTime;
        }

        public String getOtp() {
            return otp;
        }

        public LocalDateTime getExpiryTime() {
            return expiryTime;
        }
    }

    private final Map<String, OTPData> otpMap = new ConcurrentHashMap<>();
    private static final int OTP_EXPIRY_MINUTES = 5;

    public String generateOTP(String mobile) {
        String otp = String.format("%06d", new Random().nextInt(999999));
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES);
        otpMap.put(mobile, new OTPData(otp, expiryTime));

        // In production: send OTP using Twilio or SMS API
        System.out.println("Generated OTP for " + mobile + ": " + otp);
        return otp;
    }

    public boolean verifyOTP(String mobile, String otp) {
        OTPData data = otpMap.get(mobile);
        if (data == null || LocalDateTime.now().isAfter(data.getExpiryTime())) {
            otpMap.remove(mobile);
            return false;
        }

        boolean isValid = data.getOtp().equals(otp);
        if (isValid) otpMap.remove(mobile);
        return isValid;
    }
}

package com.example.donor.service;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class OtpService {

    // Memory storage for OTPs (phone -> otp)
    private Map<String, String> otpStorage = new HashMap<>();

    // ✅ Generate and Send OTP
    public void sendOtp(String phone) {
        // Securely generate a 6-digit OTP
        SecureRandom random = new SecureRandom();
        String otp = String.valueOf(100000 + random.nextInt(900000));

        // Store the OTP temporarily
        otpStorage.put(phone, otp);

        System.out.println("✅ OTP generated for " + phone + " : " + otp);
    }

    // ✅ Verify the OTP
    public boolean verifyOtp(String phone, String enteredOtp) {
        String storedOtp = otpStorage.get(phone);

        if (storedOtp == null) {
            System.out.println("❌ No OTP found for this phone: " + phone);
            return false;
        }

        if (storedOtp.equals(enteredOtp)) {
            otpStorage.remove(phone); // OTP used once only
            System.out.println("✅ OTP verified successfully for " + phone);
            return true;
        } else {
            System.out.println("❌ Invalid OTP entered for " + phone);
            return false;
        }
    }
}

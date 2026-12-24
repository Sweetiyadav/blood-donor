package com.example.donor.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.donor.entity.User;
import com.example.donor.service.OtpService;
import com.example.donor.service.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private OtpService otpService;

    // ✅ Step 1: Send OTP
    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String phone) {
        otpService.sendOtp(phone);
        return "✅ OTP sent successfully to " + phone;
    }

    // ✅ Step 2: Verify OTP + Save user
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String phone, @RequestParam String otp, @RequestBody User user) {
        boolean isValid = otpService.verifyOtp(phone, otp);
        if (isValid) {
            userService.registerUser(user);
            return "🎉 Registration successful! Thank you for being part of us ❤️";
        } else {
            return "❌ Invalid OTP. Please try again.";
        }
    }

    // ✅ Get donors based on filters
    @GetMapping("/donors")
    public List<User> getDonors(@RequestParam String bloodType, @RequestParam String city, @RequestParam String state) {
        return userService.findDonors(bloodType, city, state);
    }
}

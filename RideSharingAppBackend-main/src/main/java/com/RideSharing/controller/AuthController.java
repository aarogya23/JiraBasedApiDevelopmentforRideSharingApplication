package com.RideSharing.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.RideSharing.dto.SendOtpRequest;
import com.RideSharing.dto.VerifyOtpRequest;
import com.RideSharing.service.AuthService;
import com.RideSharing.service.OtpService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final OtpService otpService;
    private final AuthService authService;

    // ✅ Send OTP
    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestBody SendOtpRequest request) {

        otpService.generateAndSendOtp(request.getPhone());
        return ResponseEntity.ok("OTP sent successfully");
    }

    // ✅ Verify OTP & Create Account
    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody VerifyOtpRequest request) {

        otpService.validateOtp(request.getPhone(), request.getOtp());

        authService.createOrVerifyUser(request.getPhone());

        return ResponseEntity.ok("Account created successfully");
    }
}

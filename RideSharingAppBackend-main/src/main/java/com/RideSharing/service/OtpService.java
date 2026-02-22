package com.RideSharing.service;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.RideSharing.model.Otp;
import com.RideSharing.repository.OtpRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otpRepository;

    public void generateAndSendOtp(String phone) {

        String otpCode = String.valueOf(new Random().nextInt(900000) + 100000);
        long expiry = System.currentTimeMillis() + (5 * 60 * 1000); // 5 min

        otpRepository.deleteByPhone(phone);

        Otp otp = Otp.builder()
                .phone(phone)
                .otpCode(otpCode)
                .expiryTime(expiry)
                .build();

        otpRepository.save(otp);

        // TODO: Integrate SMS API here
        System.out.println("OTP for " + phone + " : " + otpCode);
    }

    public Otp validateOtp(String phone, String otpInput) {

        Otp otp = otpRepository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (System.currentTimeMillis() > otp.getExpiryTime()) {
            throw new RuntimeException("OTP expired");
        }

        if (!otp.getOtpCode().equals(otpInput)) {
            throw new RuntimeException("Invalid OTP");
        }

        return otp;
    }
}

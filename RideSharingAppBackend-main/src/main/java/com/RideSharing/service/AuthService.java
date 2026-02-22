package com.RideSharing.service;

import org.springframework.stereotype.Service;

import com.RideSharing.model.User;
import com.RideSharing.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public User createOrVerifyUser(String phone) {

        return userRepository.findByPhone(phone)
                .map(user -> {
                    user.setVerified(true);
                    return userRepository.save(user);
                })
                .orElseGet(() -> {
                    User newUser = User.builder()
                            .phone(phone)
                            .verified(true)
                            .build();
                    return userRepository.save(newUser);
                });
    }
}
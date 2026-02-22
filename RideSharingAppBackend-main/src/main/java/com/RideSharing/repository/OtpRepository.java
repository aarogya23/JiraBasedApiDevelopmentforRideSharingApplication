package com.RideSharing.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.RideSharing.model.Otp;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<Otp, Long> {

    Optional<Otp> findByPhone(String phone);

    void deleteByPhone(String phone);
}

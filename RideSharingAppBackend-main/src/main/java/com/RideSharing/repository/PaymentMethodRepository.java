package com.RideSharing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RideSharing.model.PaymentMethod;

import java.util.List;

public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {

    List<PaymentMethod> findByRiderId(Long riderId);
}
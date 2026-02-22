package com.RideSharing.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentMethod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PaymentType type;

    private boolean isDefault;

    private String details; // card number masked, wallet id, etc.

    @ManyToOne
    @JoinColumn(name = "rider_id")
    private Rider rider;
}
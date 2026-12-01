package com.dhruv.webhook.entity;

import com.dhruv.webhook.enums.DeliveryStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "delivery")
@Getter
@Setter
@NoArgsConstructor
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId;
    private Long endpointId;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    private int attemptCount;
    private Instant nextAttemptAt;
}

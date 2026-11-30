package com.dhruv.webhook.entity;

import com.dhruv.webhook.enums.EndpointStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Setter
@Getter
@Entity
@Table(name = "endpoint")
public class Endpoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String url;

    private String secret;

    @Enumerated(EnumType.STRING)
    private EndpointStatus status;

    private Instant createdAt;

}

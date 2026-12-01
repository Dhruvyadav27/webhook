package com.dhruv.webhook.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
public class EventResponse {
    private Long id;
    private String type;
    private Instant createdAt;
    private int deliveryCount;
}

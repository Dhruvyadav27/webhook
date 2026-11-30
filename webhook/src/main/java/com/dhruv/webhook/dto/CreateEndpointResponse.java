package com.dhruv.webhook.dto;

import com.dhruv.webhook.enums.EndpointStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreateEndpointResponse {

    private EndpointStatus status;
    private String url;
    private String secret;
    private Long id;
    private Instant createdAt;
}

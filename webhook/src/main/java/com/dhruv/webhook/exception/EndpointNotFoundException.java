package com.dhruv.webhook.exception;

public class EndpointNotFoundException extends RuntimeException {
    //String message = "id not found";
    public EndpointNotFoundException(Long id) {

        super("Endpoint not found: " + id);
    }
}

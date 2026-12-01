package com.dhruv.webhook.controller;

import com.dhruv.webhook.dto.EventResponse;
import com.dhruv.webhook.dto.PublishEventRequest;
import com.dhruv.webhook.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<EventResponse> publishEvent(@Valid @RequestBody PublishEventRequest request){

        EventResponse response = eventService.publish(request);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
}

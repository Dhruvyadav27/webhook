package com.dhruv.webhook.controller;

import com.dhruv.webhook.dto.CreateEndpointRequest;
import com.dhruv.webhook.dto.CreateEndpointResponse;
import com.dhruv.webhook.dto.EndpointResponse;
import com.dhruv.webhook.entity.Endpoint;
import com.dhruv.webhook.repository.EndpointRepository;
import com.dhruv.webhook.service.EndpointService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/endpoints")
public class EndpointController {

    private final EndpointService endpointService;

    public EndpointController(EndpointService endpointService) {
        this.endpointService = endpointService;
    }

    @PostMapping
    public ResponseEntity<CreateEndpointResponse> createEndpoint(
            @Valid @RequestBody CreateEndpointRequest request) {

        CreateEndpointResponse response = endpointService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping
    public ResponseEntity<List<EndpointResponse>> getAllEndpoints() {

        List<EndpointResponse> response = endpointService.list();
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<EndpointResponse> getEndpointById(@PathVariable Long id) {

        EndpointResponse response = endpointService.getById(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/{id}/disable")
    public ResponseEntity<EndpointResponse> disableEndpointById(@PathVariable Long id) {
        EndpointResponse response = endpointService.disable(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}

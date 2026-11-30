package com.dhruv.webhook.service;

import com.dhruv.webhook.dto.CreateEndpointRequest;
import com.dhruv.webhook.dto.CreateEndpointResponse;
import com.dhruv.webhook.dto.EndpointResponse;
import com.dhruv.webhook.entity.Endpoint;
import com.dhruv.webhook.enums.EndpointStatus;
import com.dhruv.webhook.exception.EndpointNotFoundException;
import com.dhruv.webhook.repository.EndpointRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.HexFormat;
import java.util.List;

@Service
public class EndpointService {

    private final ModelMapper modelMapper;
    private final EndpointRepository repository;

    public EndpointService(EndpointRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    @Transactional
    public CreateEndpointResponse create(CreateEndpointRequest request) {
        Endpoint endpoint = new Endpoint();
        endpoint.setUrl(request.getUrl());
        endpoint.setSecret(generateSecret());
        endpoint.setStatus(EndpointStatus.ACTIVE);
        endpoint.setCreatedAt(Instant.now());

        Endpoint saved = repository.save(endpoint);

        CreateEndpointResponse response = modelMapper.map(saved, CreateEndpointResponse.class);

        return response;

    }

    private String generateSecret() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        return "whsec_" + HexFormat.of().formatHex(bytes);
    }

    @Transactional(readOnly = true)
    public List<EndpointResponse> list(){
        List<Endpoint> endpoints = repository.findAll();

        return endpoints.stream()
                .map(e -> modelMapper.map(e, EndpointResponse.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public EndpointResponse getById(Long id){
        Endpoint endpoint = repository.findById(id).orElseThrow(() -> new EndpointNotFoundException(id));
        EndpointResponse response = modelMapper.map(endpoint, EndpointResponse.class);
        return response;
    }

    @Transactional
    public EndpointResponse disable(Long id){
        Endpoint endpoint = repository.findById(id).orElseThrow(() -> new EndpointNotFoundException(id));
        endpoint.setStatus(EndpointStatus.DISABLED);
        Endpoint saved = repository.save(endpoint);
        return modelMapper.map(saved, EndpointResponse.class);
    }
}

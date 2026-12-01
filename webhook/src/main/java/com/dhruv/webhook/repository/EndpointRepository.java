package com.dhruv.webhook.repository;

import com.dhruv.webhook.entity.Endpoint;
import com.dhruv.webhook.enums.EndpointStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EndpointRepository extends JpaRepository<Endpoint, Long> {
    List<Endpoint> findByStatus(EndpointStatus status);
}

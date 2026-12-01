package com.dhruv.webhook.repository;

import com.dhruv.webhook.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}

package com.dhruv.webhook.service;

import com.dhruv.webhook.dto.EventResponse;
import com.dhruv.webhook.dto.PublishEventRequest;
import com.dhruv.webhook.entity.Delivery;
import com.dhruv.webhook.entity.Endpoint;
import com.dhruv.webhook.entity.Event;
import com.dhruv.webhook.enums.DeliveryStatus;
import com.dhruv.webhook.enums.EndpointStatus;
import com.dhruv.webhook.repository.DeliveryRepository;
import com.dhruv.webhook.repository.EndpointRepository;
import com.dhruv.webhook.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final EndpointRepository endpointRepository;
    private final DeliveryRepository deliveryRepository;

    public EventService(EventRepository eventRepository, EndpointRepository endpointRepository, DeliveryRepository deliveryRepository) {
        this.eventRepository = eventRepository;
        this.endpointRepository = endpointRepository;
        this.deliveryRepository = deliveryRepository;
    }


    @Transactional
    public EventResponse publish(PublishEventRequest publishEventRequest) {
        Event event = new Event();
        event.setCreatedAt(Instant.now());
        event.setPayload(publishEventRequest.getPayload().toString());
        event.setType(publishEventRequest.getType());

        Event saved = eventRepository.save(event);

        List<Endpoint> listEndpoints = endpointRepository.findByStatus(EndpointStatus.ACTIVE);
        List<Delivery> deliveries  = new ArrayList<>();

        for (Endpoint endpoint : listEndpoints) {

            Delivery delivery = new Delivery();
            delivery.setEventId(saved.getId());
            delivery.setEndpointId(endpoint.getId());
            delivery.setStatus(DeliveryStatus.PENDING);
            delivery.setAttemptCount(0);
            delivery.setNextAttemptAt(Instant.now());

            deliveries.add(delivery);

        }

        deliveryRepository.saveAll(deliveries);

        EventResponse eventResponse = new EventResponse(saved.getId(), saved.getType(), saved.getCreatedAt(), deliveries.size());

        return eventResponse;
    }

}

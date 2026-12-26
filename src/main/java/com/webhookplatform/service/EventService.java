package com.webhookplatform.service;

import com.webhookplatform.dto.CreateEventRequest;
import com.webhookplatform.dto.DeliveryResponse;
import com.webhookplatform.entity.WebhookDelivery;
import com.webhookplatform.entity.WebhookEndpoint;
import com.webhookplatform.entity.WebhookEvent;
import com.webhookplatform.exception.ResourceNotFoundException;
import com.webhookplatform.repository.WebhookDeliveryRepository;
import com.webhookplatform.repository.WebhookEndpointRepository;
import com.webhookplatform.repository.WebhookEventRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class EventService {

    private final WebhookEventRepository repository;
    private final WebhookEndpointRepository endpointRepository;
    private final WebhookDeliveryRepository deliveryRepository;

    public EventService(
            WebhookEventRepository repository,
            WebhookEndpointRepository webhookEndpointRepository,
            WebhookDeliveryRepository webhookDeliveryRepository
    ) {

        this.repository = repository;
        this.endpointRepository = webhookEndpointRepository;
        this.deliveryRepository = webhookDeliveryRepository;
    }

    @Transactional
    public WebhookEvent createEvent(CreateEventRequest req) {
        WebhookEvent event = repository.save(
                new WebhookEvent(req.eventType(), req.payload())
        );

        List<WebhookEndpoint> endpoints = endpointRepository.findByActiveTrue();

        for (WebhookEndpoint endpoint : endpoints) {
            deliveryRepository.save(new WebhookDelivery(event, endpoint));
        }

        return event;
    }

    @Transactional(readOnly = true)
    public Page<WebhookEvent> getAllEvents(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public WebhookEvent getOneEvent(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Webhook event not found: " + id));
    }

    @Transactional
    public List<DeliveryResponse> getDeliveries(UUID eventId) {
        getOneEvent(eventId);

        return deliveryRepository.findByEvent_Id(eventId)
                .stream()
                .map(delivery -> new DeliveryResponse(
                        delivery.getId(),
                        delivery.getEndpoint().getId(),
                        delivery.getStatus(),
                        delivery.getAttemptCount(),
                        delivery.getResponseCode(),
                        delivery.getFailureReason()
                ))
                .toList();
    }
}

package com.webhookplatform.service;

import com.webhookplatform.dto.CreateEventRequest;
import com.webhookplatform.entity.WebhookEvent;
import com.webhookplatform.exception.ResourceNotFoundException;
import com.webhookplatform.repository.WebhookEventRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class EventService {

    private final WebhookEventRepository repository;

    public EventService(WebhookEventRepository repository) {
        this.repository = repository;
    }

    public WebhookEvent createEvent(CreateEventRequest req) {
        WebhookEvent event = new WebhookEvent(
                req.eventType(), req.payload()
        );

        return repository.save(event);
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
    public WebhookEvent updateOne(UUID id) {
        WebhookEvent entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Webhook event not found: " + id));

        return entity;
    }
}

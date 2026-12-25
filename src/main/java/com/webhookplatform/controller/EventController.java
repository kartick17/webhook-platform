package com.webhookplatform.controller;

import com.webhookplatform.dto.CreateEventRequest;
import com.webhookplatform.dto.DeliveryResponse;
import com.webhookplatform.entity.WebhookEvent;
import com.webhookplatform.service.EventService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<WebhookEvent> create(
            @Valid @RequestBody CreateEventRequest req
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.createEvent(req));
    }

    @GetMapping
    public ResponseEntity<Page<WebhookEvent>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getAllEvents(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebhookEvent> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getOneEvent(id));
    }

    @GetMapping("/{id}/deliveries")
    public ResponseEntity<List<DeliveryResponse>> getDeliveries(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getDeliveries(id));

    }
}

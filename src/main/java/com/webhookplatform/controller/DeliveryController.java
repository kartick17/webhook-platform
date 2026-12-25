package com.webhookplatform.controller;

import com.webhookplatform.service.DeliveryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/deliveries")
public class DeliveryController {

    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    @PostMapping("/{id}/attempt")
    public ResponseEntity<Void> startAttempt(@PathVariable UUID id) {
        service.startAttempt(id);
        return ResponseEntity.noContent().build();
    }
}

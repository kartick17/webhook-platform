package com.webhookplatform.controller;

import com.webhookplatform.service.DeliveryExecutor;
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

    private final DeliveryExecutor executor;

    public DeliveryController(DeliveryExecutor executor) {
        this.executor = executor;
    }

    @PostMapping("/{id}/attempt")
    public ResponseEntity<Void> startAttempt(@PathVariable UUID id) {
        executor.execute(id);
        return ResponseEntity.noContent().build();
    }
}

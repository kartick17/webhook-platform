package com.webhookplatform.controller;

import com.webhookplatform.dto.CreateEndpointRequest;
import com.webhookplatform.dto.UpdateEndpointRequest;
import com.webhookplatform.dto.UpdateEndpointStatusRequest;
import com.webhookplatform.entity.WebhookEndpoint;
import com.webhookplatform.service.EndpointService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/endpoints")
public class EndpointController {

    private final EndpointService endpointService;

    public EndpointController (EndpointService endpointService) {
        this.endpointService = endpointService;
    }

    @PostMapping
    public ResponseEntity<WebhookEndpoint> create(
            @Valid @RequestBody CreateEndpointRequest req
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(endpointService.createEndpoint(req));
    }

    @GetMapping
    public ResponseEntity<Page<WebhookEndpoint>> getAll(Pageable pageable) {
        return ResponseEntity.ok(endpointService.getAllEndPoint(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebhookEndpoint> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(endpointService.getOneById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebhookEndpoint> updateOne(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEndpointRequest req
            ) {
        return ResponseEntity.ok(endpointService.updateEndPoint(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOne(@PathVariable UUID id) {
        endpointService.deleteEndpoint(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<WebhookEndpoint> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEndpointStatusRequest req
    ) {
        return ResponseEntity.ok(endpointService.updateStatus(id, req));
    }
}

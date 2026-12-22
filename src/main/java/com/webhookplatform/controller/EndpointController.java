package com.webhookplatform.controller;

import com.webhookplatform.dto.CreateEndpointRequest;
import com.webhookplatform.dto.UpdateEndpointRequest;
import com.webhookplatform.entity.WebhookEndpoint;
import com.webhookplatform.service.EndpointService;
import jakarta.validation.Valid;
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
        return ResponseEntity.ok(endpointService.createEndpoint(req));
    }

    @GetMapping
    public ResponseEntity<List<WebhookEndpoint>> getAll() {
        return ResponseEntity.ok(endpointService.getAllEndPoint());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebhookEndpoint> getOne(@PathVariable UUID id) {
        return endpointService.getOneById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOne(@PathVariable UUID id) {
        boolean deleted = endpointService.deleteEndpoint(id);

        if(!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebhookEndpoint> updateOne(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEndpointRequest req
            ) {
        return endpointService.updateEndPoint(id, req)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

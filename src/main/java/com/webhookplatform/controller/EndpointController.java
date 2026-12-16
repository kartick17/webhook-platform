package com.webhookplatform.controller;

import com.webhookplatform.dto.CreateEndpointRequest;
import com.webhookplatform.service.EndpointService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/endpoints")
public class EndpointController {

    private final EndpointService endpointService;

    public EndpointController (EndpointService endpointService) {
        this.endpointService = endpointService;
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateEndpointRequest req
    ) {
        return ResponseEntity.ok(endpointService.createEndpoint(req));
    }
}

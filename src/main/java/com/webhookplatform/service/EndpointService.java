package com.webhookplatform.service;

import com.webhookplatform.dto.CreateEndpointRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class EndpointService {

    public CreateEndpointRequest createEndpoint(CreateEndpointRequest req) {
        return req;
    }
}

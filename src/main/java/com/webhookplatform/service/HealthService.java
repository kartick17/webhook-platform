package com.webhookplatform.service;

import com.webhookplatform.dto.HealthResponse;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponse getHealth() {
        return new HealthResponse(
                "UP",
                "webhook-platform"
        );
    }
}
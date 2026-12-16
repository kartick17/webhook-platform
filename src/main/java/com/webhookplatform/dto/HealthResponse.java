package com.webhookplatform.dto;

import java.time.Instant;

public record HealthResponse(
        String status,
        String application
) {}

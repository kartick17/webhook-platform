package com.webhookplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record CreateEventRequest(
        @NotBlank String eventType,
        @NotNull Map<String, Object> payload
) {}

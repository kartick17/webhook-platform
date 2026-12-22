package com.webhookplatform.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateEndpointRequest(
        @NotBlank String url,
        String description
) { }

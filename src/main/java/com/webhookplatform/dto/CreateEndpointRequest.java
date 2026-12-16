package com.webhookplatform.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateEndpointRequest(
        @NotBlank
        String url,

        @NotBlank
        String description
) {
}

package com.webhookplatform.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record CreateEndpointRequest(
        @NotBlank @URL
        String url,

        @NotBlank
        String description
) {
}

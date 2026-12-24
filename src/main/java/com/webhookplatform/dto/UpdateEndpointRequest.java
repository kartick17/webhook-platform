package com.webhookplatform.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record UpdateEndpointRequest(
        @NotBlank @URL String url,
        String description
) { }

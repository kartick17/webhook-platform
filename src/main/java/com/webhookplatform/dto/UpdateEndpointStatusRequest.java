package com.webhookplatform.dto;

import jakarta.validation.constraints.NotNull;

public record UpdateEndpointStatusRequest(
        @NotNull Boolean active
) { }

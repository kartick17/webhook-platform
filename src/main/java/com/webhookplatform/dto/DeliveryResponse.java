package com.webhookplatform.dto;

import com.webhookplatform.entity.DeliveryStatus;

import java.util.UUID;

public record DeliveryResponse(
        UUID id,
        UUID endpointId,
        DeliveryStatus status,
        int attemptCount,
        Integer responseCode,
        String failureReason
) {
}

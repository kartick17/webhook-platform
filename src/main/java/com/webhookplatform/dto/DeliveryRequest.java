package com.webhookplatform.dto;

public record DeliveryRequest(
        String url,
        Object payload
) {
}

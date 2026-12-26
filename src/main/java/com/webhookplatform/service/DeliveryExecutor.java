package com.webhookplatform.service;

import com.webhookplatform.dto.DeliveryRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import java.util.UUID;

@Service
public class DeliveryExecutor {

    private final WebhookSender webhookSender;
    private final DeliveryService deliveryService;

    public DeliveryExecutor(
            WebhookSender webhookSender,
            DeliveryService deliveryService
    ) {
        this.webhookSender = webhookSender;
        this.deliveryService = deliveryService;
    }

    public void execute(UUID id) {
        DeliveryRequest request = deliveryService.startAttempt(id);

        boolean success;

        try {
            int status = webhookSender.send(request);
            success = status >= 200 && status < 300;
        } catch (RestClientException | IllegalArgumentException e) {
            success = false;
        }

        deliveryService.completeAttempt(id, success);
    }
}


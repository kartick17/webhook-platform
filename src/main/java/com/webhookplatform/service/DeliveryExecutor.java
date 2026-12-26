package com.webhookplatform.service;

import com.webhookplatform.dto.DeliveryRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.util.UUID;

@Service
public class DeliveryExecutor {

    private final WebhookSender webhookSender;
    private final DeliveryService deliveryService;

    private static final Logger log =
            LoggerFactory.getLogger(DeliveryExecutor.class);

    public DeliveryExecutor(
            WebhookSender webhookSender,
            DeliveryService deliveryService
    ) {
        this.webhookSender = webhookSender;
        this.deliveryService = deliveryService;
    }

    public void execute(UUID id) {
        DeliveryRequest request = deliveryService.startAttempt(id);

        Integer resCode = null;
        String failureReason = null;
        boolean retryable = true;

        try {
            resCode = webhookSender.send(request);

            if(resCode < 200 || resCode >= 300) {
                failureReason = "Unexpected HTTP response";
            }

        } catch (RestClientResponseException e) {
            resCode = e.getStatusCode().value();
            failureReason = "HTTP error: " + resCode + " " + e.getStatusText();

            log.warn("Response body: {}", e.getResponseBodyAsString());
        } catch (ResourceAccessException e) {
            failureReason = "Network failure or timeout";

        } catch (RestClientException | IllegalArgumentException e) {
            failureReason = "Invalid webhook destination";
            retryable = false;
        }

        deliveryService.completeAttempt(id, resCode, failureReason, retryable);
    }
}


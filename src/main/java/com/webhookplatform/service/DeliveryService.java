package com.webhookplatform.service;

import com.webhookplatform.dto.DeliveryRequest;
import com.webhookplatform.entity.DeliveryStatus;
import com.webhookplatform.entity.WebhookDelivery;
import com.webhookplatform.exception.ResourceNotFoundException;
import com.webhookplatform.repository.WebhookDeliveryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class DeliveryService {

    private final WebhookDeliveryRepository repository;
    private final RetryPolicy retryPolicy;

    public DeliveryService(WebhookDeliveryRepository repository, RetryPolicy retryPolicy) {
        this.repository = repository;
        this.retryPolicy = retryPolicy;
    }

    @Transactional
    public DeliveryRequest startAttempt(UUID id) {
        WebhookDelivery delivery = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found: " + id));

        delivery.markProcessing();

        return new DeliveryRequest(
                delivery.getEndpoint().getUrl(),
                delivery.getEvent().getPayload()
        );
    }

    @Transactional
    public void completeAttempt(UUID id, Integer resCode, String failureReason, boolean retryable) {
        WebhookDelivery delivery = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found: " + id));

        if(resCode != null && resCode >= 200 && resCode < 300) {
            delivery.markSuccess(resCode);
        } else if (retryable && retryPolicy.shouldRetry(delivery.getAttemptCount(), resCode)) {
            delivery.scheduleRetry(resCode, failureReason, retryPolicy.calculateNextAttempt(
                    delivery.getAttemptCount()
            ));
        } else {
            delivery.markFailed(resCode, failureReason);
        }
    }

    @Transactional(readOnly = true)
    public List<UUID> getReadyRetryIds() {
        return repository
                .findByStatusAndNextAttemptAtLessThanEqual(
                        DeliveryStatus.RETRY_PENDING,
                        Instant.now()
                )
                .stream()
                .map(WebhookDelivery::getId)
                .toList();
    }
}

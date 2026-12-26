package com.webhookplatform.service;

import com.webhookplatform.dto.DeliveryRequest;
import com.webhookplatform.entity.WebhookDelivery;
import com.webhookplatform.exception.ResourceNotFoundException;
import com.webhookplatform.repository.WebhookDeliveryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Service
public class DeliveryService {

    private final WebhookDeliveryRepository repository;
    private final RestClient restClient;

    public DeliveryService(WebhookDeliveryRepository repository, RestClient restClient) {
        this.repository = repository;
        this.restClient = restClient;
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
    public void completeAttempt(UUID id, boolean success) {
        WebhookDelivery delivery = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found: " + id));

        if(success) {
            delivery.markSuccess();
        } else {
            delivery.markFailed();
        }
    }
}

package com.webhookplatform.service;

import com.webhookplatform.dto.CreateEndpointRequest;
import com.webhookplatform.dto.UpdateEndpointRequest;
import com.webhookplatform.dto.UpdateEndpointStatusRequest;
import com.webhookplatform.entity.WebhookEndpoint;
import com.webhookplatform.exception.ResourceNotFoundException;
import com.webhookplatform.repository.WebhookEndpointRepository;
import com.webhookplatform.util.WebhookUrlValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class EndpointService {

    private final WebhookEndpointRepository repository;
    public EndpointService(WebhookEndpointRepository repository) {
        this.repository = repository;
    }

    public WebhookEndpoint createEndpoint(CreateEndpointRequest req) {
        WebhookUrlValidator.validate(req.url());
        
        String url = req.url();
        String description = req.description();

        WebhookEndpoint entity = new WebhookEndpoint(url, description);

        return repository.save(entity);
    }

    @Transactional(readOnly = true)
    public Page<WebhookEndpoint> getAllEndPoint(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public WebhookEndpoint getOneById(UUID id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Webhook endpoint not found: " + id));
    }

    @Transactional
    public WebhookEndpoint updateEndPoint(UUID id, UpdateEndpointRequest req) {
        WebhookEndpoint entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Webhook endpoint not found: " + id));

        entity.setUrl(req.url());
        entity.setDescription(req.description());

        return entity;
    }

    public void deleteEndpoint(UUID id) {
        WebhookEndpoint entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Webhook endpoint not found: " + id));

        repository.delete(entity);
    }

    @Transactional
    public WebhookEndpoint updateStatus(UUID id, UpdateEndpointStatusRequest req) {
        WebhookEndpoint entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Webhook endpoint not found: " + id
                ));
        entity.setActive(req.active());

        return entity;
    }
}

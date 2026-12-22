package com.webhookplatform.service;

import com.webhookplatform.dto.CreateEndpointRequest;
import com.webhookplatform.dto.UpdateEndpointRequest;
import com.webhookplatform.entity.WebhookEndpoint;
import com.webhookplatform.exception.ResourceNotFoundException;
import com.webhookplatform.repository.WebhookEndpointRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EndpointService {

    private final WebhookEndpointRepository repository;
    public EndpointService(WebhookEndpointRepository repository) {
        this.repository = repository;
    }

    public WebhookEndpoint createEndpoint(CreateEndpointRequest req) {
        String url = req.url();
        String description = req.description();

        WebhookEndpoint entity = new WebhookEndpoint(url, description);

        return repository.save(entity);
    }

    public List<WebhookEndpoint> getAllEndPoint() {
        return repository.findAll();
    }

    public Optional<WebhookEndpoint> getOneById(UUID id) {
        return repository.findById(id);
    }

    public WebhookEndpoint updateEndPoint(UUID id, UpdateEndpointRequest req) {
        WebhookEndpoint entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Webhook endpoint not found: " + id));

        entity.setUrl(req.url());
        entity.setDescription(req.description());

        return repository.save(entity);
    }

    public void deleteEndpoint(UUID id) {
        WebhookEndpoint entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Webhook endpoint not found: " + id));

        repository.delete(entity);
    }
}

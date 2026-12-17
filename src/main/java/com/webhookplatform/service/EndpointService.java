package com.webhookplatform.service;

import com.webhookplatform.dto.CreateEndpointRequest;
import com.webhookplatform.entity.WebhookEndpoint;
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

    public boolean deleteEndpoint(UUID id) {
        if(!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}

package com.webhookplatform.service;

import com.webhookplatform.dto.DeliveryRequest;
import com.webhookplatform.util.WebhookUrlValidator;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WebhookSender {

    private final RestClient restClient;

    public WebhookSender(RestClient restClient) {
        this.restClient = restClient;
    }

    public int send(DeliveryRequest req) {
        WebhookUrlValidator.validate(req.url());

        return restClient.post()
                .uri(req.url())
                .contentType(MediaType.APPLICATION_JSON)
                .body(req.payload())
                .retrieve()
                .toBodilessEntity()
                .getStatusCode()
                .value();
    }
}

package com.webhookplatform.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class DeliveryScheduler {

    private final DeliveryService service;
    private final DeliveryExecutor executor;

    public DeliveryScheduler(
            DeliveryService service,
            DeliveryExecutor executor
    ) {
        this.service = service;
        this.executor = executor;
    }

    @Scheduled(fixedDelay = 5000)
    public void processRetries() {
        List<UUID> ids = service.getReadyRetryIds();

        for(UUID id: ids) {
            executor.execute(id);
        }
    }
}

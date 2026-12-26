package com.webhookplatform.repository;

import com.webhookplatform.entity.DeliveryStatus;
import com.webhookplatform.entity.WebhookDelivery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface WebhookDeliveryRepository extends JpaRepository<WebhookDelivery, UUID> {

    List<WebhookDelivery> findByEvent_Id(UUID eventId);

    List<WebhookDelivery> findByStatusAndNextAttemptAtLessThanEqual(
            DeliveryStatus status,
            Instant nextAttemptAt
    );
}

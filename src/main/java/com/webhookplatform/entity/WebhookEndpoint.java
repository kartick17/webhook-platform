package com.webhookplatform.entity;

import jakarta.persistence.*;

import java.util.UUID;
import java.time.Instant;

@Entity
@Table(name = "webhook_endpoints")
public class WebhookEndpoint {
    protected WebhookEndpoint() {}

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private String url;

    @Column
    private String description;

    @Column
    private boolean active = true;

    @Column(name = "created_at")
    private Instant createdAt;
}

package com.webhookplatform.entity;

import jakarta.persistence.*;

import java.util.UUID;
import java.time.Instant;

@Entity
@Table(name = "webhook_endpoints")
public class WebhookEndpoint {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private String url;

    @Column
    private String description;

    @Column
    private boolean active;

    @Column(name = "created_at")
    private Instant createdAt;

    protected WebhookEndpoint() {}

    public WebhookEndpoint(String url, String description) {
        this.url = url;
        this.description = description;
        this.createdAt = Instant.now();
        this.active = true;
    }

    public UUID getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}

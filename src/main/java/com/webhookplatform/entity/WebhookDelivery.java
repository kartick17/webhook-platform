package com.webhookplatform.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "webhook_deliveries")
public class WebhookDelivery {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id", nullable = false)
    private WebhookEvent event;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "endpoint_id", nullable = false)
    private WebhookEndpoint endpoint;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryStatus status;

    @Column(name = "attempt_count", nullable = false)
    private int attemptCount;

    @Column(name = "response_code")
    private Integer responseCode;

    @Column(name = "failure_reason")
    private String failureReason;

    @Column(name = "next_attempt_at")
    private Instant nextAttemptAt;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected WebhookDelivery() {}

    public WebhookDelivery(WebhookEvent event, WebhookEndpoint endpoint) {
        this.event = event;
        this.endpoint = endpoint;
        this.status = DeliveryStatus.PENDING;
        this.attemptCount = 0;
        this.createdAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public WebhookEndpoint getEndpoint() {
        return endpoint;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Integer getResponseCode() {
        return responseCode;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public Instant getNextAttemptAt() {
        return nextAttemptAt;
    }

    public WebhookEvent getEvent() { return event; }

    public void setStatus(DeliveryStatus status) {
        this.status = status;
    }

    public void setAttemptCount(int attemptCount) {
        this.attemptCount = attemptCount;
    }

    public void markProcessing() {
        this.status = DeliveryStatus.PROCESSING;
        this.attemptCount++;
        this.nextAttemptAt = null;
    }

    public void markSuccess(int responseCode) {
        this.status = DeliveryStatus.SUCCESS;
        this.responseCode = responseCode;
        this.failureReason = null;
        this.nextAttemptAt = null;
    }

    public void markFailed(Integer responseCode, String reason) {
        this.status = DeliveryStatus.FAILED;
        this.responseCode = responseCode;
        this.failureReason = reason;
        this.nextAttemptAt = null;
    }

    public void scheduleRetry(
            Integer resCode,
            String reason,
            Instant nextAttemptAt
    ) {
        this.status = DeliveryStatus.RETRY_PENDING;
        this.responseCode = resCode;
        this.failureReason = reason;
        this.nextAttemptAt = nextAttemptAt;
    }
}

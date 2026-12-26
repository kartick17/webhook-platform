package com.webhookplatform.service;

import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class RetryPolicy {

    private static final int MAX_ATTEMPTS = 5;
    private static final long BASE_DELAY_SECONDS = 30;

    public boolean shouldRetry(int attemptCount, Integer responseCode) {
        if(attemptCount >= MAX_ATTEMPTS) {
            return false;
        }

        return responseCode == null
                || responseCode == 408
                || responseCode == 429
                || (responseCode >= 500 && responseCode < 600);
    }

    public Instant calculateNextAttempt(int attemptCount) {
        long delay = BASE_DELAY_SECONDS * (1L << (attemptCount - 1));

        return Instant.now().plusSeconds(delay);
    }
}

ALTER TABLE webhook_deliveries
ADD COLUMN response_code INTEGER,
ADD COLUMN failure_reason VARCHAR(500);
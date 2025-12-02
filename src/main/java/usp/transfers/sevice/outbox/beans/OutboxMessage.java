package usp.transfers.sevice.outbox.beans;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
public class OutboxMessage {
    private UUID id;
    private String aggregateType;
    private String aggregateId;
    private String eventType;
    private String payload;
    private OffsetDateTime createdAt;
    private Boolean processed;
    private OffsetDateTime processedAt;
}


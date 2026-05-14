package com.example.Loan.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
public abstract class LoanEvent {

    private String eventId;
    private Long applicationId;
    private Instant occurredAt;

    public static String generateEventId() {
        return UUID.randomUUID().toString();
    }
}

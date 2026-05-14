package com.example.Loan.kafka.event.decision;

import com.example.Loan.kafka.event.LoanEvent;

import java.time.Instant;

public class LoanManualEvent extends LoanEvent {

    public LoanManualEvent(String eventId, Long applicationId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
    }
}

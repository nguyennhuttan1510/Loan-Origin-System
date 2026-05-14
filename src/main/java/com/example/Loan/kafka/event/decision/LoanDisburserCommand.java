package com.example.Loan.kafka.event.decision;

import com.example.Loan.kafka.event.LoanEvent;

import java.time.Instant;

public class LoanDisburserCommand extends LoanEvent {

    public LoanDisburserCommand(String eventId, Long applicationId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
    }
}

package com.example.Loan.kafka.event.application;

import com.example.Loan.kafka.event.LoanEvent;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class LoanSubmittedEvent extends LoanEvent {

    private BigDecimal amount;

    public LoanSubmittedEvent(String eventId, Long applicationId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
    }
}

package com.example.Loan.kafka.event.application;

import com.example.Loan.kafka.event.LoanEvent;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class LoanRequireDocumentCommand extends LoanEvent {

    private String[] requiredDocuments;

    public LoanRequireDocumentCommand(String eventId, Long applicationId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
    }
}

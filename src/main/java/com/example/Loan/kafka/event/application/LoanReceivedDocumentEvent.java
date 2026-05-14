package com.example.Loan.kafka.event.application;

import com.example.Loan.kafka.event.LoanEvent;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class LoanReceivedDocumentEvent extends LoanEvent {

    private String[] documents;
    private String[] requiredDocuments;

    public LoanReceivedDocumentEvent(String eventId, Long applicationId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
    }

    public boolean isFullDocument() {
        return documents != null && requiredDocuments != null
                && documents.length >= requiredDocuments.length;
    }
}

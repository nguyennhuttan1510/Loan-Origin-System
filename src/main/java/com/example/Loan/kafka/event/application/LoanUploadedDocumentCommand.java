package com.example.Loan.kafka.event.application;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class LoanUploadedDocumentCommand extends LoanRequireDocumentCommand {

    private String[] documents;

    public LoanUploadedDocumentCommand(String eventId, Long applicationId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
    }
}

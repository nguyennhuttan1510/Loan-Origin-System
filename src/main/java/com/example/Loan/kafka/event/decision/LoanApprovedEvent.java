package com.example.Loan.kafka.event.decision;

import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.loan.dto.CreateLoanRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class LoanApprovedEvent extends LoanEvent {

    private CreateLoanRequest payload;

    public LoanApprovedEvent(String eventId, Long applicationId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
    }
}

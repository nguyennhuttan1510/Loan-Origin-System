package com.example.Loan.kafka.event.underwriting;

import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.loan.service.AutoScoreResult;
import com.example.Loan.loan.service.RiskScoreResult;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class LoanRecommendCommand extends LoanEvent {

    private Long customerLoanId;
    private AutoScoreResult autoScoreResult;
    private RiskScoreResult riskScoreResult;

    public LoanRecommendCommand(String eventId, Long applicationId, Long customerLoanId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
        this.customerLoanId = customerLoanId;
    }
}

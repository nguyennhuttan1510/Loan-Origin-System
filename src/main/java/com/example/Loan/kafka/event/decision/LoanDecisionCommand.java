package com.example.Loan.kafka.event.decision;

import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.loan.service.AutoScoreResult;
import com.example.Loan.loan.service.RecommendationResult;
import com.example.Loan.loan.service.RiskScoreResult;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class LoanDecisionCommand extends LoanEvent {

    private Long customerLoanId;
    private AutoScoreResult autoScoreResult;
    private RiskScoreResult riskScoreResult;
    private RecommendationResult recommendationResult;

    public LoanDecisionCommand(String eventId, Long applicationId, Long customerLoanId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
        this.customerLoanId = customerLoanId;
    }
}

package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class UnderwritingListItemResponse {
    private Long id;
    private String applicationNumber;
    private UUID borrowerId;
    private BigDecimal requestedAmount;
    private Integer requestedTenureMonths;
    private Application.ApplicationStatus status;
    private Integer autoScoreTotal;
    private String autoScoreGrade;
    private Integer riskScoreTotal;
    private Application.RiskRating riskRating;
    private Application.DecisionStatus underwritingDecision;
    private LocalDateTime createdAt;
    private LocalDateTime submittedAt;
    private UUID assignedTo;
}

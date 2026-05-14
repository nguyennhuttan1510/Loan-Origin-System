package com.example.Loan.loan.mapper;

import com.example.Loan.loan.dto.ApplicationResponse;
import com.example.Loan.loan.dto.UpdateApplication;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.service.AutoScoreResult;
import com.example.Loan.loan.service.DecisionResult;
import com.example.Loan.loan.service.RecommendationResult;
import com.example.Loan.loan.service.RiskScoreResult;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class LoanApplicationMapper {
    public ApplicationResponse toDto(Application application) {
        return ApplicationResponse.builder()
                .applicationNumber(application.getApplicationNumber())
                .applicationId(application.getId())
                .channel(application.getChannel())
                .build();
    }

    public ApplicationResponse toDto(Long applicationId) {
        return ApplicationResponse.builder()
                .applicationId(applicationId)
                .build();
    }

    public Application update(Application application, AutoScoreResult autoScoreResult) {
        application.setAutoScoreCollateral(BigDecimal.valueOf(autoScoreResult.getCollateralCoverageScore()));
        application.setAutoScoreCredit(BigDecimal.valueOf(autoScoreResult.getCreditScore()));
        application.setAutoScoreGrade(autoScoreResult.getGrade());
        application.setAutoScoreIncome(BigDecimal.valueOf(autoScoreResult.getIncomeStabilityScore()));
        application.setAutoScoreTotal((int) autoScoreResult.getTotalScore());
        application.setAutoScoreEmployment(BigDecimal.valueOf(autoScoreResult.getEmploymentStabilityScore()));
        application.setAutoScoreCreditHistory(BigDecimal.valueOf(autoScoreResult.getCreditHistoryScore()));
        application.setDtiRatio(autoScoreResult.getDti());
        return application;
    }

    public Application update(Application application, RiskScoreResult riskScoreResult) {
        application.setRiskRating(riskScoreResult.getRiskRate());
        application.setRiskScoreLgd(BigDecimal.valueOf(riskScoreResult.getLossGivenScore()));
        application.setRiskScoreEad(BigDecimal.valueOf(riskScoreResult.getExposureScore()));
        application.setRiskScorePd(BigDecimal.valueOf(riskScoreResult.getProbabilityScore()));
        application.setRiskScoreTotal(riskScoreResult.getTotalRiskScore());
        application.setProbabilityOfDefaultPct(riskScoreResult.getDefaultProb());
        return application;
    }

    public Application update(Application application, RecommendationResult recommendationResult) {
        application.setRecommendedAmount(recommendationResult.getRecommendAmount());
        application.setRecommendedEmi(recommendationResult.getRecommendEMI());
        application.setRecommendedInterestRate(recommendationResult.getRecommendInterestRate());
        application.setRecommendedTenureMonths(recommendationResult.getRecommendTenure());
        return application;
    }

    public Application update(Application application, DecisionResult decisionResult) {
        application.setDecisionReason(decisionResult.getMessage());
        application.setUnderwritingDecision(decisionResult.getDecision());
        return application;
    }
}


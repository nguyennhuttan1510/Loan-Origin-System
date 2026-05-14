package com.example.Loan.kafka.consumer;

import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.kafka.event.application.LoanForwardUnderCommand;
import com.example.Loan.kafka.event.decision.LoanDecisionCommand;
import com.example.Loan.kafka.event.underwriting.*;
import com.example.Loan.kafka.producer.LoanEventPublisher;
import com.example.Loan.kafka.topics.LoanTopics;
import com.example.Loan.loan.dto.UpdateApplication;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.CustomerLoan;
import com.example.Loan.loan.repository.CustomerLoanRepository;
import com.example.Loan.loan.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Transactional
public class LoanUnderwritingConsumer {

    private final LoanStatusMachine loanStatusMachine;
    private final ApplicationService applicationService;
    private final CustomerLoanRepository customerLoanRepository;
    private final LoanEventPublisher loanEventPublisher;

    // ── Forward to underwriting ───────────────────────────────────────────────

    @KafkaListener(topics = LoanTopics.APPLICATION_TO_UNDERWRITING)
    public void onForwardToUnderwriting(LoanForwardUnderCommand event) {
        changeStatus(event);
        CustomerLoan customerLoan = customerLoanRepository.findById(1L).orElseThrow();
        LoanCreditCheckCommand cmd = new LoanCreditCheckCommand(
                LoanEvent.generateEventId(), event.getApplicationId(), 1L, Instant.now());
        cmd.setCustomerLoan(customerLoan);
        loanEventPublisher.publish(LoanTopics.UND_CREDIT_CHECK, cmd);
    }

    // ── Credit check ─────────────────────────────────────────────────────────

    @KafkaListener(topics = LoanTopics.UND_CREDIT_CHECK)
    public void onCreditCheck(LoanCreditCheckCommand event) {
        changeStatus(event);
        Application application = applicationService.getApplication(event.getApplicationId());
        AutoScoreResult autoScore = AutoScoreEngineer.calculateAutoScore(application);

        LoanCreditCheckedEvent checked = new LoanCreditCheckedEvent(
                LoanEvent.generateEventId(), event.getApplicationId(), event.getCustomerLoanId(), Instant.now());
        checked.setAutoScoreResult(autoScore);
        loanEventPublisher.publish(LoanTopics.UND_CREDIT_CHECKED, checked);
    }

    @KafkaListener(topics = LoanTopics.UND_CREDIT_CHECKED)
    public void onCreditChecked(LoanCreditCheckedEvent event) {
        applicationService.updateApplication(event.getApplicationId(), event.getAutoScoreResult());

        LoanRiskCommand cmd = new LoanRiskCommand(
                LoanEvent.generateEventId(), event.getApplicationId(), event.getCustomerLoanId(), Instant.now());
        cmd.setAutoScoreResult(event.getAutoScoreResult());
        loanEventPublisher.publish(LoanTopics.UND_RISK, cmd);
    }

    // ── Risk assessment ───────────────────────────────────────────────────────

    @KafkaListener(topics = LoanTopics.UND_RISK)
    public void onRisk(LoanRiskCommand event) {
        changeStatus(event);
        Application application = applicationService.getApplication(event.getApplicationId());
        RiskScoreResult riskScore = RiskScoreEngineer.calculateRiskScore(application);
        applicationService.updateApplication(event.getApplicationId(), riskScore);

        LoanRecommendCommand cmd = new LoanRecommendCommand(
                LoanEvent.generateEventId(), event.getApplicationId(), event.getCustomerLoanId(), Instant.now());
        cmd.setAutoScoreResult(event.getAutoScoreResult());
        cmd.setRiskScoreResult(riskScore);
        loanEventPublisher.publish(LoanTopics.UND_RECOMMEND, cmd);
    }

    // ── Recommendation ────────────────────────────────────────────────────────

    @KafkaListener(topics = LoanTopics.UND_RECOMMEND)
    public void onRecommend(LoanRecommendCommand event) {
        Application application = applicationService.getApplication(event.getApplicationId());
        RecommendationResult recommendation = RecommendationEngineer.calculateRecommend(application);
        applicationService.updateApplication(event.getApplicationId(), recommendation);

        LoanDecisionCommand cmd = new LoanDecisionCommand(
                LoanEvent.generateEventId(), event.getApplicationId(), event.getCustomerLoanId(), Instant.now());
        loanEventPublisher.publish(LoanTopics.DECISION, cmd);
    }

    // ── helpers ───────────────────────────────────────────────────────────────

    private void changeStatus(LoanEvent event) {
        Application application = applicationService.getApplication(event.getApplicationId());
        Application.ApplicationStatus next = loanStatusMachine.next(
                application.getStatus(), event.getClass().getSimpleName());
        applicationService.updateApplication(
                event.getApplicationId(), UpdateApplication.builder().status(next).build());
    }
}

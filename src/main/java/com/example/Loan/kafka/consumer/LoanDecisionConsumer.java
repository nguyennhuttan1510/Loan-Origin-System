package com.example.Loan.kafka.consumer;

import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.kafka.event.decision.*;
import com.example.Loan.kafka.producer.LoanEventPublisher;
import com.example.Loan.kafka.topics.LoanTopics;
import com.example.Loan.loan.dto.CreateLoanRequest;
import com.example.Loan.loan.dto.UpdateApplication;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Transactional
public class LoanDecisionConsumer {

    private final LoanStatusMachine loanStatusMachine;
    private final ApplicationService applicationService;
    private final LoanService loanService;
    private final LoanEventPublisher loanEventPublisher;

    // ── Decision ─────────────────────────────────────────────────────────────

    @KafkaListener(topics = LoanTopics.DECISION)
    public void onDecision(LoanDecisionCommand event) {
        Application application = applicationService.getApplication(event.getApplicationId());
        DecisionResult decision = DecisionEngineer.calculateDecision(application);
        applicationService.updateApplication(event.getApplicationId(), decision);

        switch (decision.getDecision()) {
            case APPROVED -> {
                LoanApprovedEvent approved = new LoanApprovedEvent(
                        LoanEvent.generateEventId(), event.getApplicationId(), Instant.now());
                changeStatus(approved);
                loanEventPublisher.publish(LoanTopics.DECISION_APPROVED, approved);
            }
            case REJECTED -> {
                LoanRejectedEvent rejected = new LoanRejectedEvent(
                        LoanEvent.generateEventId(), event.getApplicationId(), Instant.now());
                changeStatus(rejected);
                loanEventPublisher.publish(LoanTopics.DECISION_REJECTED, rejected);
            }
            case MANUAL_REVIEW -> {
                LoanManualEvent manual = new LoanManualEvent(
                        LoanEvent.generateEventId(), event.getApplicationId(), Instant.now());
                changeStatus(manual);
            }
            default -> throw new IllegalStateException("Unsupported decision: " + decision.getDecision());
        }
    }

    // ── Approved → create loan ────────────────────────────────────────────────

    @KafkaListener(topics = LoanTopics.DECISION_APPROVED)
    public void onApproved(LoanApprovedEvent event) {
        changeStatus(event);
        loanService.createLoan(CreateLoanRequest.builder()
                .loanApplicationId(event.getApplicationId())
                .build());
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

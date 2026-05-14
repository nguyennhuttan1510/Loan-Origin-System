package com.example.Loan.kafka.consumer;

import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.kafka.event.application.LoanForwardUnderCommand;
import com.example.Loan.kafka.event.application.LoanRequireDocumentCommand;
import com.example.Loan.kafka.event.application.LoanSubmittedEvent;
import com.example.Loan.kafka.producer.LoanEventPublisher;
import com.example.Loan.kafka.topics.LoanTopics;
import com.example.Loan.loan.dto.UpdateApplication;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.service.ApplicationService;
import com.example.Loan.loan.service.LoanStatusMachine;
import com.example.Loan.product.models.LoanProduct;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Transactional
public class LoanApplicationConsumer {

    private final LoanStatusMachine loanStatusMachine;
    private final ApplicationService applicationService;
    private final LoanEventPublisher loanEventPublisher;

    @KafkaListener(topics = LoanTopics.APPLICATION_SUBMITTED)
    public void onSubmitted(LoanSubmittedEvent event) {
        changeStatus(event);
        Application application = applicationService.getApplication(event.getApplicationId());
        LoanProduct loanProduct = application.getLoanProduct();
        ObjectMapper mapper = new ObjectMapper();
        String[] requiredDocuments = mapper.readValue(loanProduct.getRequiredDocuments(), String[].class);
        if (requiredDocuments == null || requiredDocuments.length == 0) {
            forwardToUnderwriting(event.getApplicationId(), event.getClass().getSimpleName());
        } else {
            requireDocuments(event.getApplicationId(), requiredDocuments);
        }
    }

    @KafkaListener(topics = LoanTopics.APPLICATION_REQUIRE_DOC)
    public void onRequireDocuments(LoanRequireDocumentCommand event) {
        changeStatus(event);
    }

    // ── helpers ──────────────────────────────────────────────────────────────

    private void requireDocuments(Long applicationId, String[] documents) {
        LoanRequireDocumentCommand cmd = new LoanRequireDocumentCommand(
                LoanEvent.generateEventId(), applicationId, Instant.now());
        cmd.setRequiredDocuments(documents);
        loanEventPublisher.publish(LoanTopics.APPLICATION_REQUIRE_DOC, cmd);
    }

    private void forwardToUnderwriting(Long applicationId, String prevEvent) {
        LoanForwardUnderCommand cmd = new LoanForwardUnderCommand(
                LoanEvent.generateEventId(), applicationId, Instant.now());
        cmd.setPrevEvent(prevEvent);
        loanEventPublisher.publish(LoanTopics.APPLICATION_TO_UNDERWRITING, cmd);
    }

    private void changeStatus(LoanEvent event) {
        Application application = applicationService.getApplication(event.getApplicationId());
        Application.ApplicationStatus next = loanStatusMachine.next(
                application.getStatus(), event.getClass().getSimpleName());
        applicationService.updateApplication(
                event.getApplicationId(), UpdateApplication.builder().status(next).build());
    }
}

package com.example.Loan.kafka.consumer;

import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.kafka.event.application.LoanForwardUnderCommand;
import com.example.Loan.kafka.event.application.LoanReceivedDocumentEvent;
import com.example.Loan.kafka.event.application.LoanUploadedDocumentCommand;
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
public class LoanDocumentConsumer {

    private final LoanStatusMachine loanStatusMachine;
    private final ApplicationService applicationService;
    private final LoanEventPublisher loanEventPublisher;

    @KafkaListener(topics = LoanTopics.APPLICATION_UPLOADED_DOC)
    public void onDocumentUploaded(LoanUploadedDocumentCommand event) {
        Application application = applicationService.getApplication(event.getApplicationId());
        LoanProduct loanProduct = application.getLoanProduct();
        ObjectMapper mapper = new ObjectMapper();
        String[] requiredDocuments = mapper.readValue(loanProduct.getRequiredDocuments(), String[].class);
        event.setRequiredDocuments(requiredDocuments);

        LoanReceivedDocumentEvent received = new LoanReceivedDocumentEvent(
                LoanEvent.generateEventId(), event.getApplicationId(), Instant.now());
        received.setRequiredDocuments(requiredDocuments);
        received.setDocuments(event.getDocuments());

        if (!received.isFullDocument()) {
            return;
        }

        changeStatus(event);
        forwardToUnderwriting(event.getApplicationId(), event.getClass().getSimpleName());
    }

    // ── helpers ──────────────────────────────────────────────────────────────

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

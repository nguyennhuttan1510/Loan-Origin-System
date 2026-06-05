package com.example.Loan.loan.service;

import com.example.Loan.loan.model.Application;
import org.springframework.stereotype.Component;

@Component
public class LoanStatusMachine {
    public Application.ApplicationStatus next(Application.ApplicationStatus current, String eventType) {

        return switch (current) {
            case DRAFT -> eventType.equals("LoanSubmittedEvent") //LoanSubmittedDraftEvent
                    ? Application.ApplicationStatus.SUBMITTED : throwError();

            case SUBMITTED -> switch (eventType) {
                case "LoanRequireDocumentCommand" -> Application.ApplicationStatus.PENDING_DOCUMENTS;
                case "LoanForwardUnderCommand" -> Application.ApplicationStatus.UNDER_REVIEW;
                case "LoanCanceled" -> Application.ApplicationStatus.CANCELLED;
                default -> throwError();
            };

            case PENDING_DOCUMENTS -> switch (eventType) {
                case "LoanUploadedDocumentCommand" -> Application.ApplicationStatus.DOCUMENTS_RECEIVED;
                case "LoanCanceled" -> Application.ApplicationStatus.CANCELLED;
                default -> throwError();
            };

            case DOCUMENTS_RECEIVED -> switch (eventType) {
                case "LoanForwardUnderCommand" -> Application.ApplicationStatus.UNDER_REVIEW;
                case "LoanCanceled" -> Application.ApplicationStatus.CANCELLED;
                default -> throwError();
            };

            case UNDER_REVIEW -> switch (eventType) {
                case "LoanRiskCommand" -> Application.ApplicationStatus.RISK_ASSESSMENT;
                case "LoanCreditCheckCommand" -> Application.ApplicationStatus.CREDIT_CHECK;
                case "LoanRejectedEvent" -> Application.ApplicationStatus.REJECTED;
                case "LoanCanceled" -> Application.ApplicationStatus.CANCELLED;
                default -> throwError();
            };

            case CREDIT_CHECK -> switch (eventType) {
                case "LoanRiskCommand" -> Application.ApplicationStatus.RISK_ASSESSMENT;
                case "LoanRejectedEvent" -> Application.ApplicationStatus.REJECTED;
                case "LoanCanceled" -> Application.ApplicationStatus.CANCELLED;
                default -> throwError();
            };

            case RISK_ASSESSMENT -> switch (eventType) {
                case "LoanApprovedEvent" -> Application.ApplicationStatus.APPROVED;
                case "LoanRejectedEvent" -> Application.ApplicationStatus.REJECTED;
                case "LoanManualEvent" -> Application.ApplicationStatus.CONDITIONALLY_APPROVED;
                case "LoanCanceled" -> Application.ApplicationStatus.CANCELLED;
                default -> throwError();
            };

            case APPROVED, CONDITIONALLY_APPROVED -> switch (eventType) {
                case "LoanApprovedEvent" -> Application.ApplicationStatus.CONVERTED_TO_LOAN;
                case "LoanCanceled" -> Application.ApplicationStatus.CANCELLED;
                default -> throwError();
            };

            default -> throwError();
        };
    }

    private Application.ApplicationStatus throwError() {
        throw new IllegalStateException("Invalid transition");
    }
}

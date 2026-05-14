package com.example.Loan.loan.service;

import com.example.Loan.authentication.service.AuthService;
import com.example.Loan.loan.dto.ApplicationRequest;
import com.example.Loan.loan.dto.ApplicationResponse;
import com.example.Loan.loan.dto.PosApplicationRequest;
import com.example.Loan.loan.dto.SelfApplicationRequest;
import com.example.Loan.loan.dto.StaffApplicationRequest;
import com.example.Loan.loan.dto.UpdateApplication;
import com.example.Loan.loan.dto.UpdateApplicationRequest;
import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.kafka.event.application.LoanForwardUnderCommand;
import com.example.Loan.kafka.event.application.LoanSubmittedEvent;
import com.example.Loan.kafka.event.application.LoanUploadedDocumentCommand;
import com.example.Loan.kafka.event.decision.LoanApprovedEvent;
import com.example.Loan.kafka.producer.LoanEventPublisher;
import com.example.Loan.kafka.topics.LoanTopics;
import com.example.Loan.loan.mapper.LoanApplicationMapper;
import com.example.Loan.loan.mapper.LoanApplicationStructMapper;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.repository.LoanApplicationRepository;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.product.service.LoanProductService;
import com.example.Loan.user.model.User;
import com.example.Loan.user.service.UserService;
import com.example.Loan.utils.helper.DateTime;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final UserService userService;
    private final AuthService authService;
    private final LoanProductService loanProductService;
    private final LoanApplicationMapper loanApplicationMapper;
    private final LoanEventPublisher loanEventPublisher;
    private final LoanApplicationStructMapper loanApplicationStructMapper;

    public ApplicationResponse createSelfApplication(SelfApplicationRequest request, User borrower) {
        LoanProduct loanProduct = loanProductService.getProduct(request.getProductId());
        Application application = Application.builder()
                .applicationNumber(UUID.randomUUID().toString())
                .borrower(borrower)
                .loanProduct(loanProduct)
                .requestedAmount(request.getRequestAmount())
                .requestedTenureMonths(request.getRequestedTenureMonths())
                .purpose(request.getPurpose())
                .hasCollateral(request.getHasCollateral())
                .hasGuarantor(request.getHasGuarantor())
                .status(Application.ApplicationStatus.DRAFT)
                .age(DateTime.calculateAge(request.getDateOfBirth()))
                .channel(Application.ApplicationChannel.CUSTOMER_SELF)
                .applicationSource("CUSTOMER_SELF")
                .build();
        return loanApplicationMapper.toDto(loanApplicationRepository.save(application));
    }

    public ApplicationResponse createStaffApplication(StaffApplicationRequest request, User staff) {
        User borrower = authService.getOrRegister(request.getCustomer());
        LoanProduct loanProduct = loanProductService.getProduct(request.getProductId());
        Application application = Application.builder()
                .applicationNumber(UUID.randomUUID().toString())
                .borrower(borrower)
                .loanProduct(loanProduct)
                .requestedAmount(request.getRequestAmount())
                .requestedTenureMonths(request.getRequestedTenureMonths())
                .purpose(request.getPurpose())
                .hasCollateral(request.getHasCollateral())
                .hasGuarantor(request.getHasGuarantor())
                .status(Application.ApplicationStatus.DRAFT)
                .age(DateTime.calculateAge(request.getDateOfBirth()))
                .channel(Application.ApplicationChannel.STAFF)
                .createdBy(staff)
                .internalNotes(request.getNotes())
                .applicationSource("STAFF")
                .build();
        return loanApplicationMapper.toDto(loanApplicationRepository.save(application));
    }

    public ApplicationResponse createPosApplication(PosApplicationRequest request, User operator) {
        User borrower = authService.getOrRegister(request.getCustomer());
        LoanProduct loanProduct = loanProductService.getProduct(request.getProductId());
        Application application = Application.builder()
                .applicationNumber(UUID.randomUUID().toString())
                .borrower(borrower)
                .loanProduct(loanProduct)
                .requestedAmount(request.getRequestAmount())
                .requestedTenureMonths(request.getRequestedTenureMonths())
                .purpose(request.getPurpose())
                .hasCollateral(request.getHasCollateral())
                .hasGuarantor(request.getHasGuarantor())
                .status(Application.ApplicationStatus.DRAFT)
                .age(DateTime.calculateAge(request.getDateOfBirth()))
                .channel(Application.ApplicationChannel.POS)
                .createdBy(operator)
                .applicationSource(request.getPosTerminalId())
                .build();
        return loanApplicationMapper.toDto(loanApplicationRepository.save(application));
    }

    public ApplicationResponse createApplication(ApplicationRequest applicationRequest) {
        // get user or create new user
        User user = authService.getOrRegister(applicationRequest.getUser());

        LoanProduct loanProduct = loanProductService.getProduct(applicationRequest.getProductId());
        Application loanApplication = Application.builder()
                .applicationNumber(UUID.randomUUID().toString())
                .borrower(user)
                .loanProduct(loanProduct)
                .requestedAmount(applicationRequest.getRequestAmount())
                .requestedTenureMonths(applicationRequest.getRequestedTenureMonths())
                .purpose(applicationRequest.getPurpose())
                .hasCollateral(applicationRequest.getHasCollateral())
                .hasGuarantor(applicationRequest.getHasGuarantor())
                .status(applicationRequest.getStatus())
                .age(DateTime.calculateAge(applicationRequest.getDateOfBirth()))
                .build();

        Application loanApplicationCreated = loanApplicationRepository.save(loanApplication);
        return loanApplicationMapper.toDto(loanApplicationCreated);
    }

    public ApplicationResponse getApplicationMapper(Long id) {
        Application application = loanApplicationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found application"));
        return loanApplicationMapper.toDto(application);
    }


    public ApplicationResponse submitApplication(Long loanApplicationID) {
        Application loanApplication = loanApplicationRepository.findById(loanApplicationID).orElseThrow(() ->
                new ResourceNotFoundException("LoanApplication not found with id " + loanApplicationID));

        if (!loanApplication.canBeSubmitted()) {
            throw new RuntimeException("Loan application have not enough to submit");
        }

        LoanSubmittedEvent event = new LoanSubmittedEvent(
                LoanEvent.generateEventId(),
                loanApplicationID,
                Instant.now()
        );
        loanEventPublisher.publish(LoanTopics.APPLICATION_SUBMITTED, event);
        return loanApplicationMapper.toDto(loanApplication);
    }

    public ApplicationResponse uploadDocument(Long loanApplicationId, String[] documents) {
        LoanUploadedDocumentCommand event = new LoanUploadedDocumentCommand(LoanEvent.generateEventId(), loanApplicationId, Instant.now());
        event.setDocuments(documents);
        loanEventPublisher.publish(LoanTopics.APPLICATION_UPLOADED_DOC, event);
        return loanApplicationMapper.toDto(loanApplicationId);
    }

    public ApplicationResponse sendApplicationDataToUnd(Long id) {
        //validate application


        LoanForwardUnderCommand event = new LoanForwardUnderCommand(LoanEvent.generateEventId(), id, Instant.now());
        loanEventPublisher.publish(LoanTopics.APPLICATION_TO_UNDERWRITING, event);
        return loanApplicationMapper.toDto(id);
    }

    public ApplicationResponse approveManualCondition(Long id) {
        LoanApprovedEvent loanApprovedEvent = new LoanApprovedEvent(LoanEvent.generateEventId(), id, Instant.now());
        loanEventPublisher.publish(LoanTopics.DECISION_APPROVED, loanApprovedEvent);
        return loanApplicationMapper.toDto(id);
    }

    /**
     * UPDATE LOAN APPLICATION
     *
     */


    @Transactional
    public ApplicationResponse updateApplication(Long loanApplicationId, UpdateApplication payload) {
        Application loanApplication = loanApplicationRepository.findById(loanApplicationId).orElseThrow();
        Application loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload, loanApplication);
        loanApplicationRepository.save(loanApplicationUpdate);
        return loanApplicationMapper.toDto(loanApplicationUpdate);
    }

    @Transactional
    public ApplicationResponse updateApplication(Long loanApplicationId, UpdateApplicationRequest payload) {
        Application loanApplication = loanApplicationRepository.findById(loanApplicationId).orElseThrow();
        Application loanApplicationUpdate = null;

        if (payload.getCustomerInfo() != null) {
            loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload.getCustomerInfo(), loanApplication);
        }
        if (payload.getCicInfo() != null) {
            loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload.getCicInfo(), loanApplication);
        }
        if (payload.getAssetsInfo() != null) {
            loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload.getAssetsInfo(), loanApplication);
        }
        if (payload.getJobInfo() != null) {
            loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload.getJobInfo(), loanApplication);
        }
        if (payload.getLoanInfo() != null) {
            loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload.getLoanInfo(), loanApplication);
        }
        if (payload.getFinanceInfo() != null) {
            loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload.getFinanceInfo(), loanApplication);
            loanApplicationUpdate.calculateTotalIncome();
        }

        if (loanApplicationUpdate == null) throw new IllegalArgumentException("Bad request");
        loanApplicationRepository.save(loanApplicationUpdate);
        return loanApplicationMapper.toDto(loanApplicationUpdate);
    }

    @Transactional
    public ApplicationResponse updateApplication(Long loanApplicationId, AutoScoreResult autoScoreResult) {
        Application application = loanApplicationRepository.findById(loanApplicationId).orElseThrow();
        Application applicationUpdated = loanApplicationMapper.update(application, autoScoreResult);
        loanApplicationRepository.save(applicationUpdated);
        return loanApplicationMapper.toDto(applicationUpdated);
    }

    @Transactional
    public ApplicationResponse updateApplication(Long loanApplicationId, RiskScoreResult riskScoreResult) {
        Application application = loanApplicationRepository.findById(loanApplicationId).orElseThrow();
        Application applicationUpdated = loanApplicationMapper.update(application, riskScoreResult);
        loanApplicationRepository.save(applicationUpdated);
        return loanApplicationMapper.toDto(applicationUpdated);
    }

    @Transactional
    public ApplicationResponse updateApplication(Long loanApplicationId, RecommendationResult recommendationResult) {
        Application application = loanApplicationRepository.findById(loanApplicationId).orElseThrow();
        Application applicationUpdated = loanApplicationMapper.update(application, recommendationResult);
        loanApplicationRepository.save(applicationUpdated);
        return loanApplicationMapper.toDto(applicationUpdated);
    }

    @Transactional
    public ApplicationResponse updateApplication(Long loanApplicationId, DecisionResult decisionResult) {
        Application application = loanApplicationRepository.findById(loanApplicationId).orElseThrow();
        Application applicationUpdated = loanApplicationMapper.update(application, decisionResult);
        loanApplicationRepository.save(applicationUpdated);
        return loanApplicationMapper.toDto(applicationUpdated);
    }


    public Application getApplication(Long id) {
        return loanApplicationRepository.findById(id).orElseThrow();
    }
}

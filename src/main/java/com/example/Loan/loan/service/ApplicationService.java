package com.example.Loan.loan.service;

import com.example.Loan.loan.dto.ApplicationFormDataResponse;
import com.example.Loan.loan.dto.ApplicationRequest;
import com.example.Loan.loan.dto.ApplicationResponse;
import com.example.Loan.loan.dto.PosApplicationRequest;
import com.example.Loan.loan.dto.SelfApplicationRequest;
import com.example.Loan.loan.dto.StaffApplicationRequest;
import com.example.Loan.loan.dto.UnderwritingApproveRequest;
import com.example.Loan.loan.dto.UnderwritingDetailResponse;
import com.example.Loan.loan.dto.UnderwritingListItemResponse;
import com.example.Loan.loan.dto.UnderwritingRejectRequest;
import com.example.Loan.loan.dto.UpdateApplication;
import com.example.Loan.loan.dto.UpdateApplicationRequest;
import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.kafka.event.application.LoanForwardUnderCommand;
import com.example.Loan.kafka.event.application.LoanSubmittedEvent;
import com.example.Loan.kafka.event.application.LoanUploadedDocumentCommand;
import com.example.Loan.kafka.event.decision.LoanApprovedEvent;
import com.example.Loan.kafka.event.decision.LoanRejectedEvent;
import com.example.Loan.kafka.producer.LoanEventPublisher;
import com.example.Loan.kafka.topics.LoanTopics;
import com.example.Loan.loan.mapper.LoanApplicationMapper;
import com.example.Loan.loan.mapper.LoanApplicationStructMapper;
import com.example.Loan.loan.mapper.UnderwritingMapper;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.repository.LoanApplicationRepository;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.product.service.LoanProductService;
import com.example.Loan.userservice.client.UserServiceClient;
import com.example.Loan.userservice.dto.BorrowerInfoResponse;
import com.example.Loan.userservice.dto.GetOrRegisterRequest;
import com.example.Loan.userservice.dto.GetOrRegisterResponse;
import com.example.Loan.utils.helper.DateTime;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final UserServiceClient userServiceClient;
    private final LoanProductService loanProductService;
    private final LoanApplicationMapper loanApplicationMapper;
    private final LoanEventPublisher loanEventPublisher;
    private final LoanApplicationStructMapper loanApplicationStructMapper;
    private final UnderwritingMapper underwritingMapper;

    private static final List<Application.ApplicationStatus> UNDERWRITING_STATUSES = List.of(
            Application.ApplicationStatus.UNDER_REVIEW,
            Application.ApplicationStatus.RISK_ASSESSMENT,
            Application.ApplicationStatus.CREDIT_CHECK,
            Application.ApplicationStatus.CONDITIONALLY_APPROVED
    );

    public ApplicationResponse createSelfApplication(SelfApplicationRequest request, UUID borrowerId) {
        LoanProduct loanProduct = loanProductService.getProduct(request.getProductId());
        Application application = Application.builder()
                .applicationNumber(UUID.randomUUID().toString())
                .borrowerId(borrowerId)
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

    public ApplicationResponse createStaffApplication(StaffApplicationRequest request, UUID staffId) {
        GetOrRegisterResponse gorResult = userServiceClient.getOrRegister(GetOrRegisterRequest.builder()
                .phoneNumber(request.getCustomer().getPhoneNumber())
                .nationalId(request.getCustomer().getNationalId())
                .fullName(request.getCustomer().getCustomerName())
                .national(request.getCustomer().getNational())
                .build());
        UUID borrowerId = gorResult.getUserCode();
        LoanProduct loanProduct = loanProductService.getProduct(request.getProductId());
        Application application = Application.builder()
                .applicationNumber(UUID.randomUUID().toString())
                .borrowerId(borrowerId)
                .loanProduct(loanProduct)
                .requestedAmount(request.getRequestAmount())
                .requestedTenureMonths(request.getRequestedTenureMonths())
                .purpose(request.getPurpose())
                .hasCollateral(request.getHasCollateral())
                .hasGuarantor(request.getHasGuarantor())
                .status(Application.ApplicationStatus.DRAFT)
                .age(DateTime.calculateAge(request.getDateOfBirth()))
                .channel(Application.ApplicationChannel.STAFF)
                .createdBy(staffId)
                .internalNotes(request.getNotes())
                .applicationSource("STAFF")
                .build();
        return loanApplicationMapper.toDto(loanApplicationRepository.save(application));
    }

    public ApplicationResponse createPosApplication(PosApplicationRequest request, UUID operatorId) {
        GetOrRegisterResponse gorResult = userServiceClient.getOrRegister(GetOrRegisterRequest.builder()
                .phoneNumber(request.getCustomer().getPhoneNumber())
                .nationalId(request.getCustomer().getNationalId())
                .fullName(request.getCustomer().getCustomerName())
                .national(request.getCustomer().getNational())
                .build());
        UUID borrowerId = gorResult.getUserCode();
        LoanProduct loanProduct = loanProductService.getProduct(request.getProductId());
        Application application = Application.builder()
                .applicationNumber(UUID.randomUUID().toString())
                .borrowerId(borrowerId)
                .loanProduct(loanProduct)
                .requestedAmount(request.getRequestAmount())
                .requestedTenureMonths(request.getRequestedTenureMonths())
                .purpose(request.getPurpose())
                .hasCollateral(request.getHasCollateral())
                .hasGuarantor(request.getHasGuarantor())
                .status(Application.ApplicationStatus.DRAFT)
                .age(DateTime.calculateAge(request.getDateOfBirth()))
                .channel(Application.ApplicationChannel.POS)
                .createdBy(operatorId)
                .applicationSource(request.getPosTerminalId())
                .build();
        return loanApplicationMapper.toDto(loanApplicationRepository.save(application));
    }

    public ApplicationResponse createApplication(ApplicationRequest applicationRequest) {
        GetOrRegisterResponse gorResult = userServiceClient.getOrRegister(GetOrRegisterRequest.builder()
                .phoneNumber(applicationRequest.getUser().getPhoneNumber())
                .nationalId(applicationRequest.getUser().getNationalId())
                .fullName(applicationRequest.getUser().getCustomerName())
                .national(applicationRequest.getUser().getNational())
                .build());
        UUID borrowerId = gorResult.getUserCode();

        LoanProduct loanProduct = loanProductService.getProductByName(applicationRequest.getProductName());
        Application loanApplication = Application.builder()
                .applicationNumber(UUID.randomUUID().toString())
                .borrowerId(borrowerId)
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

    @Transactional(readOnly = true)
    public ApplicationFormDataResponse getApplicationFormData(Long id) {
        Application app = loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id));

        String loanProductCode = app.getLoanProduct() != null ? app.getLoanProduct().getProductCode() : null;
        Long   loanProductId   = app.getLoanProduct() != null ? app.getLoanProduct().getId() : null;
        String loanProductName = app.getLoanProduct() != null ? app.getLoanProduct().getProductName() : null;

        BorrowerInfoResponse borrower = null;
        if (app.getBorrowerId() != null) {
            borrower = userServiceClient.getByCode(app.getBorrowerId());
        }

        return ApplicationFormDataResponse.builder()
                // identity
                .id(app.getId())
                .applicationNumber(app.getApplicationNumber())
                .borrowerId(app.getBorrowerId() != null ? app.getBorrowerId().toString() : null)
                .borrower(borrower)
                .borrowerName("")
                // personal info
                .dateOfBirth(app.getDateOfBirth() != null ? app.getDateOfBirth().toString() : null)
                .nationalId(app.getNationalId())
                .phoneNumber(app.getPhoneNumber())
                .gender(app.getGender() != null ? app.getGender().name() : null)
                .maritalStatus(app.getMaritalStatus() != null ? app.getMaritalStatus().name() : null)
                .numberOfDependents(app.getNumberOfDependents())
                .educationLevel(app.getEducationLevel() != null ? app.getEducationLevel().name() : null)
                // loan request
                .loanProductId(loanProductId)
                .loanProductCode(loanProductCode)
                .loanProductName(loanProductName)
                .requestedAmount(app.getRequestedAmount() != null ? app.getRequestedAmount().longValue() : null)
                .requestedTenureMonths(app.getRequestedTenureMonths())
                .purpose(app.getPurpose())
                .purposeDetails(app.getPurposeDetails())
                .channel(app.getChannel() != null ? app.getChannel().name() : null)
                // employment
                .employmentType(app.getEmploymentType() != null ? app.getEmploymentType().name() : null)
                .employerName(app.getEmployerName())
                .industry(app.getIndustry())
                .jobTitle(app.getJobTitle())
                .employmentDurationMonths(app.getEmploymentDurationMonths())
                .employmentStartDate(app.getEmploymentStartDate() != null ? app.getEmploymentStartDate().toString() : null)
                .contractType(app.getContractType() != null ? app.getContractType().name() : null)
                .employerAddress(app.getEmployerAddress())
                // income
                .incomeSource(app.getOtherIncomeSource())
                .monthlyExpenses(app.getMonthlyExpenses() != null ? app.getMonthlyExpenses().longValue() : null)
                .livingExpenses(app.getMonthlyExpenses() != null ? String.valueOf(app.getMonthlyExpenses().longValue()) : null)
                .expensesBreakdown(app.getExpensesBreakdown())
                .existingDebts(app.getExistingDebts() != null ? app.getExistingDebts().longValue() : null)
                .debtsDetails(app.getDebtsDetails())
                // location
                .permanentAddress(app.getPermanentAddress())
                .addressLine1(app.getCurrentAddress())
                .residenceType(app.getResidenceType() != null ? app.getResidenceType().name() : null)
                .residenceDurationMonths(app.getResidenceDurationMonths())
                .yearsAtAddress(app.getResidenceDurationMonths() != null
                        ? String.valueOf(app.getResidenceDurationMonths() / 12) : null)
                // emergency contact
                .emergencyContactPhone(app.getEmergencyContactPhone())
                .emergencyContactName(app.getEmergencyContactName())
                .emergencyContactRelationship(app.getEmergencyContactRelationship())
                // assets
                .totalAssets(app.getTotalAssets() != null ? app.getTotalAssets().longValue() : null)
                .movableAssets(app.getMovableAssets() != null ? app.getMovableAssets().longValue() : null)
                .depositAssets(app.getDepositAssets() != null ? app.getDepositAssets().longValue() : null)
                .assetsDetails(app.getAssetsDetails())
                .hasCollateral(app.getHasCollateral())
                .collateralDescription(app.getCollateralDescription())
                .estimatedCollateralValue(app.getEstimatedCollateralValue() != null
                        ? app.getEstimatedCollateralValue().longValue() : 0L)
                .hasGuarantor(app.getHasGuarantor())
                .numberOfGuarantors(app.getNumberOfGuarantors())
                // financials
                .monthlyIncome(app.getMonthlyIncome() != null ? app.getMonthlyIncome().longValue() : 0L)
                .otherIncome(app.getOtherIncome() != null ? app.getOtherIncome().longValue() : 0L)
                .totalMonthlyIncome(app.getTotalMonthlyIncome() != null ? app.getTotalMonthlyIncome().longValue() : 0L)
                .monthlyDebtPayments(app.getMonthlyDebtPayments() != null ? app.getMonthlyDebtPayments().longValue() : 0L)
                .dtiRatio(app.getDtiRatio() != null ? app.getDtiRatio().doubleValue() : 0.0)
                // CIC
                .cicScore(app.getCicScore() != null ? app.getCicScore() : 0)
                .creditHistoryYears(app.getCreditHistoryYears() != null ? app.getCreditHistoryYears() : 0)
                .totalLoansCount(app.getTotalLoansCount())
                .closedLoansCount(app.getClosedLoansCount())
                .activeLoansCount(app.getActiveLoansCount())
                .latePaymentCount(app.getLatePaymentCount())
                .maxDaysLate(app.getMaxDaysLate())
                .hasDefaultHistory(app.getHasDefaultHistory())
                .onTimePaymentPercentage(app.getOnTimePaymentPercentage() != null
                        ? app.getOnTimePaymentPercentage().doubleValue() : null)
                .totalCreditLimit(app.getTotalCreditLimit() != null ? app.getTotalCreditLimit().longValue() : 0L)
                .totalDebtOutstanding(app.getTotalDebtOutstanding() != null ? app.getTotalDebtOutstanding().longValue() : 0L)
                .creditUtilizationRatio(app.getCreditUtilizationRatio() != null
                        ? app.getCreditUtilizationRatio().doubleValue() : 0.0)
                .inquiriesLast6Months(app.getInquiriesLast6Months())
                // repayment
                .repaymentMethod(app.getRequestedRepaymentFrequency() != null
                        ? app.getRequestedRepaymentFrequency().name() : null)
                // auto score
                .autoScoreCredit(app.getAutoScoreCredit() != null ? app.getAutoScoreCredit().doubleValue() : null)
                .autoScoreIncome(app.getAutoScoreIncome() != null ? app.getAutoScoreIncome().doubleValue() : null)
                .autoScoreEmployment(app.getAutoScoreEmployment() != null ? app.getAutoScoreEmployment().doubleValue() : null)
                .autoScoreCreditHistory(app.getAutoScoreCreditHistory() != null ? app.getAutoScoreCreditHistory().doubleValue() : null)
                .autoScoreCollateral(app.getAutoScoreCollateral() != null ? app.getAutoScoreCollateral().doubleValue() : null)
                .autoScoreTotal(app.getAutoScoreTotal() != null ? app.getAutoScoreTotal() : 0)
                .autoScoreGrade(app.getAutoScoreGrade())
                // risk score
                .riskScorePd(app.getRiskScorePd() != null ? app.getRiskScorePd().doubleValue() : null)
                .riskScoreLgd(app.getRiskScoreLgd() != null ? app.getRiskScoreLgd().doubleValue() : null)
                .riskScoreEad(app.getRiskScoreEad() != null ? app.getRiskScoreEad().doubleValue() : null)
                .riskScoreTotal(app.getRiskScoreTotal() != null ? app.getRiskScoreTotal() : 0)
                .riskRating(app.getRiskRating() != null ? app.getRiskRating().name() : null)
                .expectedCreditLoss(app.getExpectedCreditLoss() != null ? app.getExpectedCreditLoss().longValue() : null)
                .probabilityOfDefaultPct(app.getProbabilityOfDefaultPct() != null ? app.getProbabilityOfDefaultPct().doubleValue() : null)
                // recommendations
                .recommendedAmount(app.getRecommendedAmount() != null ? app.getRecommendedAmount().longValue() : null)
                .recommendedInterestRate(app.getRecommendedInterestRate() != null ? app.getRecommendedInterestRate().doubleValue() : null)
                .recommendedTenureMonths(app.getRecommendedTenureMonths())
                .recommendedEmi(app.getRecommendedEmi() != null ? app.getRecommendedEmi().longValue() : null)
                .totalInterest(app.getTotalInterest() != null ? app.getTotalInterest().longValue() : null)
                .totalRepaymentAmount(app.getTotalRepaymentAmount() != null ? app.getTotalRepaymentAmount().longValue() : null)
                .projectedDtiRatio(app.getProjectedDtiRatio() != null ? app.getProjectedDtiRatio().doubleValue() : null)
                // decision
                .status(app.getStatus().name())
                .underwritingDecision(app.getUnderwritingDecision() != null ? app.getUnderwritingDecision().name() : null)
                .decisionReason(app.getDecisionReason())
                .conditionsRequired(app.getConditionsRequired())
                .rejectionReason(app.getRejectionReason())
                // review
                .assignedTo(app.getAssignedTo() != null ? app.getAssignedTo().toString() : null)
                .assignedAt(app.getAssignedAt() != null ? app.getAssignedAt().toString() : null)
                .reviewedBy(app.getReviewedBy() != null ? app.getReviewedBy().toString() : null)
                .reviewerNotes(app.getReviewerNotes())
                .internalNotes(app.getInternalNotes())
                // tracking
                .createdBy(app.getCreatedBy() != null ? app.getCreatedBy().toString() : null)
                .applicationSource(app.getApplicationSource())
                .referralCode(app.getReferralCode())
                // timestamps
                .submittedAt(app.getSubmittedAt() != null ? app.getSubmittedAt().toString() : null)
                .reviewedAt(app.getReviewedAt() != null ? app.getReviewedAt().toString() : null)
                .expiresAt(app.getExpiresAt() != null ? app.getExpiresAt().toString() : null)
                .createdAt(app.getCreatedAt() != null ? app.getCreatedAt().toString() : null)
                .updatedAt(app.getUpdatedAt() != null ? app.getUpdatedAt().toString() : null)
                // ── Step 1 new ────────────────────────────────────────────────────────
                .nationalIdIssueDate(app.getNationalIdIssueDate() != null ? app.getNationalIdIssueDate().toString() : null)
                .nationalIdIssuePlace(app.getNationalIdIssuePlace())
                .landlinePhone(app.getLandlinePhone())
                .hasRelationship(app.getHasRelationship() != null ? app.getHasRelationship().name() : null)
                // ── Step 2 new ────────────────────────────────────────────────────────
                .employerPhone(app.getEmployerPhone())
                .businessIncome(app.getBusinessIncome() != null ? app.getBusinessIncome().longValue() : null)
                .rentalIncome(app.getRentalIncome() != null ? app.getRentalIncome().longValue() : null)
                // ── Step 3 new ────────────────────────────────────────────────────────
                .emergencyContactAddress(app.getEmergencyContactAddress())
                .referenceName2(app.getReferenceName2())
                .referencePhone2(app.getReferencePhone2())
                .referenceRelation2(app.getReferenceRelation2())
                .existingCustomer(app.getExistingCustomer())
                .accountNumber(app.getAccountNumber())
                .coborrowerName(app.getCoborrowerName())
                .coborrowerDateOfBirth(app.getCoborrowerDateOfBirth() != null ? app.getCoborrowerDateOfBirth().toString() : null)
                .coborrowerGender(app.getCoborrowerGender())
                .coborrowerIdNumber(app.getCoborrowerIdNumber())
                .coborrowerIdIssueDate(app.getCoborrowerIdIssueDate() != null ? app.getCoborrowerIdIssueDate().toString() : null)
                .coborrowerIdIssuePlace(app.getCoborrowerIdIssuePlace())
                .coborrowerCurrentAddress(app.getCoborrowerCurrentAddress())
                .coborrowerMobilePhone(app.getCoborrowerMobilePhone())
                .coborrowerMonthlyIncome(app.getCoborrowerMonthlyIncome() != null ? app.getCoborrowerMonthlyIncome().longValue() : null)
                // ── Step 4 new ────────────────────────────────────────────────────────
                .addressLine2(app.getAddressLine2())
                .city(app.getCity())
                .state(app.getState())
                .postalCode(app.getPostalCode())
                .country(app.getCountry())
                // ── Step 5 new ────────────────────────────────────────────────────────
                .loanMethod(app.getLoanMethod() != null ? app.getLoanMethod().name() : null)
                .repaymentSource(app.getRepaymentSource())
                .principalRepaymentPeriod(app.getPrincipalRepaymentPeriod() != null ? app.getPrincipalRepaymentPeriod().name() : null)
                .interestRepaymentPeriod(app.getInterestRepaymentPeriod() != null ? app.getInterestRepaymentPeriod().name() : null)
                .principalRepaymentMethod(app.getPrincipalRepaymentMethod() != null ? app.getPrincipalRepaymentMethod().name() : null)
                .repaymentAccountNumber(app.getRepaymentAccountNumber())
                .collateralType(app.getCollateralType() != null ? app.getCollateralType().name() : null)
                .collateralOwnerType(app.getCollateralOwnerType() != null ? app.getCollateralOwnerType().name() : null)
                .insurancePackage(app.getInsurancePackage() != null ? app.getInsurancePackage().name() : null)
                .insurancePaymentMethod(app.getInsurancePaymentMethod() != null ? app.getInsurancePaymentMethod().name() : null)
                .build();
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
            if (payload.getCustomerInfo().getDateOfBirth() != null) {
                LocalDate dob = payload.getCustomerInfo().getDateOfBirth();
                loanApplicationUpdate.setAge(DateTime.calculateAge(dob));
            }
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
            if (payload.getLoanInfo().getLoanProduct() != null && !payload.getLoanInfo().getLoanProduct().isBlank()) {
                LoanProduct product = loanProductService.getProductByName(payload.getLoanInfo().getLoanProduct());
                loanApplicationUpdate.setLoanProduct(product);
            }
        }
        if (payload.getFinanceInfo() != null) {
            loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload.getFinanceInfo(), loanApplication);
            loanApplicationUpdate.calculateTotalIncome();
        }
        if (payload.getRelationshipInfo() != null) {
            loanApplicationUpdate = loanApplicationStructMapper.updateLoanApplicationFromDto(payload.getRelationshipInfo(), loanApplication);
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

    // ── Underwriting Dashboard ────────────────────────────────────────────────

    public Page<UnderwritingListItemResponse> listUnderwritingQueue(Pageable pageable,
                                                                     Application.ApplicationStatus statusFilter) {
        Page<Application> page = (statusFilter != null && UNDERWRITING_STATUSES.contains(statusFilter))
                ? loanApplicationRepository.findByStatusIn(List.of(statusFilter), pageable)
                : loanApplicationRepository.findByStatusIn(UNDERWRITING_STATUSES, pageable);
        return page.map(underwritingMapper::toListItem);
    }

    public UnderwritingDetailResponse getUnderwritingDetail(Long id) {
        Application app = loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id));
        return underwritingMapper.toDetail(app);
    }

    @Transactional
    public UnderwritingDetailResponse approveUnderwriting(Long id, UnderwritingApproveRequest request, UUID reviewerId) {
        Application app = loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id));
        if (!UNDERWRITING_STATUSES.contains(app.getStatus())) {
            throw new IllegalStateException("Application status '" + app.getStatus() + "' is not eligible for manual approval");
        }
        app.setReviewedBy(reviewerId);
        app.setReviewedAt(LocalDateTime.now());
        app.setReviewerNotes(request.getReviewerNotes());
        loanApplicationRepository.save(app);

        LoanApprovedEvent event = new LoanApprovedEvent(LoanEvent.generateEventId(), id, Instant.now());
        loanEventPublisher.publish(LoanTopics.DECISION_APPROVED, event);
        return underwritingMapper.toDetail(app);
    }

    @Transactional
    public UnderwritingDetailResponse rejectUnderwriting(Long id, UnderwritingRejectRequest request, UUID reviewerId) {
        Application app = loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id));
        if (!UNDERWRITING_STATUSES.contains(app.getStatus())) {
            throw new IllegalStateException("Application status '" + app.getStatus() + "' is not eligible for manual rejection");
        }
        app.setReviewedBy(reviewerId);
        app.setReviewedAt(LocalDateTime.now());
        app.setRejectionReason(request.getRejectionReason());
        app.setReviewerNotes(request.getReviewerNotes());
        // Set status directly to REJECTED (bypass state machine for manual reject from any eligible state)
        app.setStatus(Application.ApplicationStatus.REJECTED);
        loanApplicationRepository.save(app);

        LoanRejectedEvent event = new LoanRejectedEvent(LoanEvent.generateEventId(), id, Instant.now());
        loanEventPublisher.publish(LoanTopics.DECISION_REJECTED, event);
        return underwritingMapper.toDetail(app);
    }
}

package com.example.Loan.loan.model;

import com.example.Loan.product.models.LoanProduct;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entity đại diện cho đơn xin vay
 * Đây là bước đầu tiên trong quy trình vay, trước khi được chuyển thành Loan
 */
@Entity
@Table(name = "loan_applications", indexes = {
        @Index(name = "idx_app_number", columnList = "applicationNumber"),
        @Index(name = "idx_app_borrower", columnList = "borrower_id"),
        @Index(name = "idx_app_status", columnList = "status"),
        @Index(name = "idx_app_product", columnList = "loan_product_id"),
        @Index(name = "idx_app_submitted", columnList = "submittedAt")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Mã số đơn xin vay duy nhất
     * VD: APP-2024-001234
     */
    @Column(nullable = false, unique = true, length = 50)
    private String applicationNumber;

    // ==================== QUAN HỆ ====================

    /**
     * Người vay
     */
    @Column(name = "borrower_id", columnDefinition = "uuid")
    private UUID borrowerId;

    /**
     * Sản phẩm vay
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_product_id", nullable = false)
    private LoanProduct loanProduct;

    /**
     * Khoản vay được tạo từ đơn này (nếu được phê duyệt)
     */
    @OneToOne(mappedBy = "loanApplication")
    private Loan loan;

    // ==================== THÔNG TIN VAY ====================

    /**
     * Số tiền vay yêu cầu (VND)
     */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedAmount;

    /**
     * Kỳ hạn yêu cầu (tháng)
     */
    @Column(nullable = false)
    private Integer requestedTenureMonths;

    /**
     * Tần suất trả nợ mong muốn
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private LoanProduct.RepaymentFrequency requestedRepaymentFrequency;

    /**
     * Mục đích vay
     */
    @Column(nullable = false, columnDefinition = "TEXT")
    private String purpose;

    /**
     * Mô tả chi tiết mục đích vay
     */
    @Column(columnDefinition = "TEXT")
    private String purposeDetails;

    @Enumerated(EnumType.STRING)
    @Column(name = "loan_method", length = 30)
    private LoanMethod loanMethod;

    @Column(name = "repayment_source", length = 500)
    private String repaymentSource;

    @Enumerated(EnumType.STRING)
    @Column(name = "repayment_method", length = 50)
    private RepaymentMethod repaymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "principal_repayment_period", length = 30)
    private LoanProduct.RepaymentFrequency principalRepaymentPeriod;

    @Enumerated(EnumType.STRING)
    @Column(name = "interest_repayment_period", length = 30)
    private LoanProduct.RepaymentFrequency interestRepaymentPeriod;

    @Enumerated(EnumType.STRING)
    @Column(name = "principal_repayment_method", length = 30)
    private PrincipalRepaymentMethod principalRepaymentMethod;

    @Column(name = "repayment_account_number", length = 50)
    private String repaymentAccountNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "collateral_type", length = 30)
    private CollateralType collateralType;

    @Enumerated(EnumType.STRING)
    @Column(name = "collateral_owner_type", length = 30)
    private CollateralOwnerType collateralOwnerType;

    @Enumerated(EnumType.STRING)
    @Column(name = "insurance_package", length = 10)
    private InsurancePackage insurancePackage;

    @Enumerated(EnumType.STRING)
    @Column(name = "insurance_payment_method", length = 20)
    private InsurancePaymentMethod insurancePaymentMethod;

    // ==================== THÔNG TIN VIỆC LÀM ====================

    /**
     * Loại hình việc làm
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private EmploymentType employmentType;

    /**
     * Tên công ty/doanh nghiệp
     */
    @Column(length = 200)
    private String employerName;

    /**
     * Địa chỉ công ty
     */
    @Column(length = 500)
    private String employerAddress;

    /**
     * Ngành nghề
     */
    @Column(length = 100)
    private String industry;

    /**
     * Chức vụ/Vị trí công việc
     */
    @Column(length = 100)
    private String jobTitle;

    /**
     * Thời gian làm việc (tháng)
     */
    private Integer employmentDurationMonths;

    /**
     * Ngày bắt đầu làm việc
     */
    private LocalDate employmentStartDate;

    /**
     * Loại hợp đồng lao động
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private ContractType contractType;

    @Column(name = "employer_phone", length = 20)
    private String employerPhone;

    @Column(name = "business_income", precision = 15, scale = 2)
    private BigDecimal businessIncome;

    @Column(name = "rental_income", precision = 15, scale = 2)
    private BigDecimal rentalIncome;

    // ==================== THÔNG TIN TÀI CHÍNH ====================

    /**
     * Thu nhập hàng tháng (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal monthlyIncome;

    /**
     * Thu nhập khác (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal otherIncome;

    /**
     * Nguồn thu nhập khác
     */
    @Column(length = 500)
    private String otherIncomeSource;

    /**
     * Tổng thu nhập hàng tháng (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal totalMonthlyIncome;

    /**
     * Chi tiêu hàng tháng (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal monthlyExpenses;

    /**
     * Chi tiết chi tiêu
     */
    @Column(columnDefinition = "TEXT")
    private String expensesBreakdown;

    /**
     * Các khoản nợ hiện tại (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal existingDebts;

    /**
     * Chi tiết các khoản nợ
     */
    @Column(columnDefinition = "TEXT")
    private String debtsDetails;

    /**
     * Số tiền trả nợ hàng tháng (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal monthlyDebtPayments;

    /**
     * Tỷ lệ DTI (Debt to Income)
     * Tự động tính: monthlyDebtPayments / totalMonthlyIncome
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal dtiRatio;

    // ==================== TÀI SẢN ====================

    /**
     * Tổng giá trị tài sản (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal totalAssets;

    /**
     * Chi tiết tài sản
     */
    @Column(columnDefinition = "TEXT")
    private String assetsDetails;

    @Column(name = "movable_assets", precision = 15, scale = 2)
    private BigDecimal movableAssets;

    @Column(name = "deposit_assets", precision = 15, scale = 2)
    private BigDecimal depositAssets;

    /**
     * Có tài sản thế chấp không
     */
    @Column(nullable = false)
    private Boolean hasCollateral = false;

    /**
     * Mô tả tài sản thế chấp
     */
    @Column(columnDefinition = "TEXT")
    private String collateralDescription;

    /**
     * Giá trị ước tính tài sản thế chấp (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal estimatedCollateralValue;

    // ==================== THÔNG TIN CÁ NHÂN ====================

    @Column(name = "age", nullable = false)
    private Integer age;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "national_id", length = 20)
    private String nationalId;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 10)
    private Gender gender;

    /**
     * Tình trạng hôn nhân
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private MaritalStatus maritalStatus;

    /**
     * Số người phụ thuộc
     */
    private Integer numberOfDependents = 0;

    /**
     * Trình độ học vấn
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private EducationLevel educationLevel;

    /**
     * Loại nhà ở
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private ResidenceType residenceType;

    /**
     * Thời gian ở địa chỉ hiện tại (tháng)
     */
    private Integer residenceDurationMonths;

    /**
     * Địa chỉ thường trú
     */
    @Column(length = 500)
    private String permanentAddress;

    /**
     * Địa chỉ hiện tại
     */
    @Column(length = 500)
    private String currentAddress;

    @Column(name = "address_line2", length = 500)
    private String addressLine2;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "state", length = 100)
    private String state;

    @Column(name = "postal_code", length = 10)
    private String postalCode;

    @Column(name = "country", length = 50)
    private String country;

    /**
     * Số điện thoại khẩn cấp
     */
    @Column(length = 20)
    private String emergencyContactPhone;

    /**
     * Tên người liên hệ khẩn cấp
     */
    @Column(length = 100)
    private String emergencyContactName;

    /**
     * Quan hệ với người liên hệ khẩn cấp
     */
    @Column(length = 50)
    private String emergencyContactRelationship;

    // ── Thông tin CMND / liên lạc bổ sung (FE-only) ─────────────────────────────

    @Column(name = "national_id_issue_date")
    private LocalDate nationalIdIssueDate;

    @Column(name = "national_id_issue_place", length = 200)
    private String nationalIdIssuePlace;

    @Column(name = "landline_phone", length = 20)
    private String landlinePhone;

    @Enumerated(EnumType.STRING)
    @Column(name = "has_relationship", length = 20)
    private HasRelationship hasRelationship;

    // ==================== THÔNG TIN NGƯỜI BẢO LÃNH ====================

    /**
     * Có người bảo lãnh không
     */
    @Column(nullable = false)
    private Boolean hasGuarantor = false;

    /**
     * Số lượng người bảo lãnh
     */
    private Integer numberOfGuarantors = 0;

    // ── Người tham chiếu 2 & thông tin bổ sung (FE-only) ────────────────────────

    @Column(name = "emergency_contact_address", length = 500)
    private String emergencyContactAddress;

    @Column(name = "reference_name2", length = 100)
    private String referenceName2;

    @Column(name = "reference_phone2", length = 20)
    private String referencePhone2;

    @Column(name = "reference_relation2", length = 50)
    private String referenceRelation2;

    @Column(name = "existing_customer", length = 10)
    private String existingCustomer;

    @Column(name = "account_number", length = 50)
    private String accountNumber;

    // ── Thông tin người đồng trả nợ (FE-only, denormalized) ─────────────────────

    @Column(name = "coborrower_name", length = 200)
    private String coborrowerName;

    @Column(name = "coborrower_date_of_birth")
    private LocalDate coborrowerDateOfBirth;

    @Column(name = "coborrower_gender", length = 10)
    private String coborrowerGender;

    @Column(name = "coborrower_id_number", length = 20)
    private String coborrowerIdNumber;

    @Column(name = "coborrower_id_issue_date")
    private LocalDate coborrowerIdIssueDate;

    @Column(name = "coborrower_id_issue_place", length = 200)
    private String coborrowerIdIssuePlace;

    @Column(name = "coborrower_current_address", length = 500)
    private String coborrowerCurrentAddress;

    @Column(name = "coborrower_mobile_phone", length = 20)
    private String coborrowerMobilePhone;

    @Column(name = "coborrower_monthly_income", precision = 15, scale = 2)
    private BigDecimal coborrowerMonthlyIncome;

    // ==================== CREDIT BUREAU DATA (CIC) ====================

    @Column(name = "cic_score")
    private Integer cicScore;

    @Column(name = "credit_history_years")
    private Integer creditHistoryYears;

    @Column(name = "total_loans_count")
    @Builder.Default
    private Integer totalLoansCount = 0;

    @Column(name = "closed_loans_count")
    @Builder.Default
    private Integer closedLoansCount = 0;

    @Column(name = "active_loans_count")
    @Builder.Default
    private Integer activeLoansCount = 0;

    @Column(name = "late_payment_count")
    @Builder.Default
    private Integer latePaymentCount = 0;

    @Column(name = "max_days_late")
    @Builder.Default
    private Integer maxDaysLate = 0;

    @Column(name = "has_default_history")
    @Builder.Default
    private Boolean hasDefaultHistory = false;

    @Column(name = "on_time_payment_percentage", precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal onTimePaymentPercentage = new BigDecimal("100.00");

    @Column(name = "total_credit_limit", precision = 15, scale = 2)
    private BigDecimal totalCreditLimit;

    @Column(name = "total_debt_outstanding", precision = 15, scale = 2)
    private BigDecimal totalDebtOutstanding;

    @Column(name = "credit_utilization_ratio", precision = 5, scale = 2)
    private BigDecimal creditUtilizationRatio;

    @Column(name = "inquiries_last_6_months")
    @Builder.Default
    private Integer inquiriesLast6Months = 0;

    // ==================== CALCULATED SCORES - AUTO SCORE ====================

    @Column(name = "auto_score_credit", precision = 5, scale = 2)
    private BigDecimal autoScoreCredit;

    @Column(name = "auto_score_income", precision = 5, scale = 2)
    private BigDecimal autoScoreIncome;

    @Column(name = "auto_score_employment", precision = 5, scale = 2)
    private BigDecimal autoScoreEmployment;

    @Column(name = "auto_score_credit_history", precision = 5, scale = 2)
    private BigDecimal autoScoreCreditHistory;

    @Column(name = "auto_score_collateral", precision = 5, scale = 2)
    private BigDecimal autoScoreCollateral;

    @Column(name = "auto_score_total")
    private Integer autoScoreTotal;

    @Column(name = "auto_score_grade", length = 5)
    private String autoScoreGrade;

    // ==================== CALCULATED SCORES - RISK SCORE ====================

    @Column(name = "risk_score_pd", precision = 5, scale = 2)
    private BigDecimal riskScorePd;

    @Column(name = "risk_score_lgd", precision = 5, scale = 2)
    private BigDecimal riskScoreLgd;

    @Column(name = "risk_score_ead", precision = 5, scale = 2)
    private BigDecimal riskScoreEad;

    @Column(name = "risk_score_total")
    private Integer riskScoreTotal;

    @Enumerated(EnumType.STRING)
    @Column(name = "risk_rating", length = 20)
    private RiskRating riskRating;

    @Column(name = "expected_credit_loss", precision = 15, scale = 2)
    private BigDecimal expectedCreditLoss;

    @Column(name = "probability_of_default_pct", precision = 5, scale = 2)
    private BigDecimal probabilityOfDefaultPct;

    // ==================== RECOMMENDATIONS ====================

    @Column(name = "recommended_amount", precision = 15, scale = 2)
    private BigDecimal recommendedAmount;

    @Column(name = "recommended_interest_rate", precision = 5, scale = 2)
    private BigDecimal recommendedInterestRate;

    @Column(name = "recommended_tenure_months")
    private Integer recommendedTenureMonths;

    @Column(name = "recommended_emi", precision = 15, scale = 2)
    private BigDecimal recommendedEmi;

    @Column(name = "total_interest", precision = 15, scale = 2)
    private BigDecimal totalInterest;

    @Column(name = "total_repayment_amount", precision = 15, scale = 2)
    private BigDecimal totalRepaymentAmount;

    @Column(name = "projected_dti_ratio", precision = 5, scale = 2)
    private BigDecimal projectedDtiRatio;

    // ==================== DECISION ====================

    @Enumerated(EnumType.STRING)
    @Column(name = "underwriting_decision", length = 20)
    private DecisionStatus underwritingDecision;

    @Column(name = "decision_reason", columnDefinition = "TEXT")
    private String decisionReason;

    @Column(name = "conditions_required", columnDefinition = "TEXT")
    private String conditionsRequired;

    // ==================== ĐÁNH GIÁ & PHÊ DUYỆT ====================

    /**
     * Trạng thái đơn
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ApplicationStatus status = ApplicationStatus.DRAFT;

    /**
     * Người được gán xem xét
     */
    @Column(name = "assigned_to", columnDefinition = "uuid")
    private UUID assignedTo;

    /**
     * Ngày gán
     */
    private LocalDateTime assignedAt;

    /**
     * Lý do từ chối (nếu có)
     */
    @Column(columnDefinition = "TEXT")
    private String rejectionReason;

    /**
     * Người phê duyệt/từ chối
     */
    @Column(name = "reviewed_by", columnDefinition = "uuid")
    private UUID reviewedBy;

    /**
     * Ngày phê duyệt/từ chối
     */
    private LocalDateTime reviewedAt;

    /**
     * Ghi chú của người xét duyệt
     */
    @Column(columnDefinition = "TEXT")
    private String reviewerNotes;

    /**
     * Ghi chú nội bộ
     */
    @Column(columnDefinition = "TEXT")
    private String internalNotes;

    // ==================== THỜI GIAN ====================

    /**
     * Ngày nộp đơn
     */
    private LocalDateTime submittedAt;

    /**
     * Ngày hết hạn đơn
     */
    private LocalDateTime expiresAt;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // ==================== TRACKING ====================

    /**
     * Nguồn đơn vay (web, mobile app, agent...)
     */
    @Column(length = 50)
    private String applicationSource;

    /**
     * Kênh tạo đơn (customer self-service, staff, POS)
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "channel", length = 30)
    private ApplicationChannel channel;

    /**
     * Nhân viên tạo đơn thay cho khách (staff/POS channel)
     */
    @Column(name = "created_by", columnDefinition = "uuid")
    private UUID createdBy;

    /**
     * Mã giới thiệu (referral code)
     */
    @Column(length = 50)
    private String referralCode;

    /**
     * IP address nộp đơn
     */
    @Column(length = 50)
    private String ipAddress;

    /**
     * User agent
     */
    @Column(length = 500)
    private String userAgent;

    // ==================== ENUMS ====================

    /**
     * Trạng thái đơn xin vay
     */
    @Getter
    public enum ApplicationStatus {
        DRAFT("Bản thảo"),
        SUBMITTED("Đã nộp"),
        UNDER_REVIEW("Đang xem xét"),
        PENDING_DOCUMENTS("Chờ tài liệu bổ sung"),
        DOCUMENTS_RECEIVED("Đã nhận tài liệu"),
        RISK_ASSESSMENT("Đang đánh giá rủi ro"),
        CREDIT_CHECK("Đang kiểm tra tín dụng"),
        APPROVED("Đã phê duyệt"),
        CONDITIONALLY_APPROVED("Phê duyệt có điều kiện"),
        REJECTED("Từ chối"),
        WITHDRAWN("Khách hàng rút đơn"),
        EXPIRED("Đã hết hạn"),
        CONVERTED_TO_LOAN("Đã chuyển thành khoản vay"),
        ON_HOLD("Tạm giữ"),
        CANCELLED("Đã hủy");

        private final String vietnameseName;

        ApplicationStatus(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Loại hình việc làm
     */
    @Getter
    public enum EmploymentType {
        FULL_TIME("Toàn thời gian"),
        PART_TIME("Bán thời gian"),
        SELF_EMPLOYED("Tự kinh doanh"),
        FREELANCER("Freelancer"),
        CONTRACT("Hợp đồng"),
        RETIRED("Đã nghỉ hưu"),
        STUDENT("Sinh viên"),
        UNEMPLOYED("Thất nghiệp"),
        HOMEMAKER("Nội trợ");

        private final String vietnameseName;

        EmploymentType(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Loại hợp đồng
     */
    @Getter
    public enum ContractType {
        PERMANENT("Hợp đồng không xác định thời hạn"),
        FIXED_TERM("Hợp đồng xác định thời hạn"),
        PROBATION("Hợp đồng thử việc"),
        SEASONAL("Hợp đồng theo mùa vụ"),
        CONSULTANT("Hợp đồng tư vấn");

        private final String vietnameseName;

        ContractType(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Giới tính
     */
    @Getter
    public enum Gender {
        MALE("Nam"),
        FEMALE("Nữ");

        private final String vietnameseName;

        Gender(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Tình trạng hôn nhân
     */
    @Getter
    public enum MaritalStatus {
        SINGLE("Độc thân"),
        MARRIED("Đã kết hôn"),
        DIVORCED("Đã ly hôn"),
        WIDOWED("Góa"),
        SEPARATED("Ly thân");

        private final String vietnameseName;

        MaritalStatus(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Trình độ học vấn
     */
    @Getter
    public enum EducationLevel {
        PRIMARY("Tiểu học"),
        SECONDARY("Trung học cơ sở"),
        HIGH_SCHOOL("Trung học phổ thông"),
        VOCATIONAL("Trung cấp nghề"),
        COLLEGE("Cao đẳng"),
        BACHELOR("Đại học"),
        MASTER("Thạc sĩ"),
        DOCTORATE("Tiến sĩ"),
        OTHER("Khác");

        private final String vietnameseName;

        EducationLevel(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Loại nhà ở
     */
    @Getter
    public enum ResidenceType {
        OWNED("Sở hữu"),
        MORTGAGED("Đang thế chấp"),
        RENTED("Thuê"),
        LIVING_WITH_PARENTS("Sống với bố mẹ"),
        LIVING_WITH_FAMILY("Sống với gia đình"),
        COMPANY_PROVIDED("Do công ty cung cấp"),
        OTHER("Khác");

        private final String vietnameseName;

        ResidenceType(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Xếp hạng rủi ro
     */
    @Getter
    public enum RiskRating {
        VERY_LOW("Rất thấp"),
        LOW("Thấp"),
        MEDIUM("Trung bình"),
        HIGH("Cao"),
        VERY_HIGH("Rất cao");

        private final String vietnameseName;

        RiskRating(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }
    }

    public enum DecisionStatus {
        PENDING,
        APPROVED,
        MANUAL_REVIEW,
        REJECTED
    }

    public enum ApplicationChannel {
        CUSTOMER_SELF,
        STAFF,
        POS
    }

    /**
     * Quan hệ tín dụng với BIDV
     */
    public enum HasRelationship {
        EXISTING,
        NEW
    }

    /**
     * Phương thức vay
     */
    public enum LoanMethod {
        INSTALLMENT,
        CREDIT_LINE,
        OVERDRAFT
    }

    /**
     * Hình thức trả nợ gốc
     */
    public enum PrincipalRepaymentMethod {
        EQUAL,
        INSTALLMENT_METHOD,
        FLEXIBLE
    }

    /**
     * Phương thức trả nợ
     */
    @Getter
    public enum RepaymentMethod {
        CASH("Nộp tiền mặt"),
        TRANSFER("Chuyển khoản"),
        AUTO("Tự động trừ tài khoản");

        private final String vietnameseName;
        RepaymentMethod(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }
    }

    /**
     * Loại tài sản bảo đảm
     */
    @Getter
    public enum CollateralType {
        REAL_ESTATE("Bất động sản"),
        VEHICLE("Phương tiện vận tải"),
        DEPOSIT("Tiền gửi"),
        SECURITIES("Chứng khoán"),
        NONE("Không có");

        private final String vietnameseName;

        CollateralType(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Loại chủ sở hữu tài sản bảo đảm
     */
    public enum CollateralOwnerType {
        BORROWER,
        SPOUSE,
        CO_OWNER,
        THIRD_PARTY
    }

    /**
     * Gói bảo hiểm
     */
    @Getter
    public enum InsurancePackage {
        A("Gói A"),
        B("Gói B"),
        NONE("Không tham gia");

        private final String vietnameseName;

        InsurancePackage(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Hình thức thanh toán bảo hiểm
     */
    public enum InsurancePaymentMethod {
        LUMP_SUM,
        ANNUAL
    }

    // ==================== HELPER METHODS ====================

    /**
     * Tính tỷ lệ DTI (Debt to Income)
     */
    public void calculateDtiRatio() {
        if (totalMonthlyIncome != null && totalMonthlyIncome.compareTo(BigDecimal.ZERO) > 0
                && monthlyDebtPayments != null) {
            this.dtiRatio = monthlyDebtPayments
                    .divide(totalMonthlyIncome, 4, RoundingMode.UP)
                    .multiply(new BigDecimal("100"));
        }
    }

    /**
     * Tính tổng thu nhập
     */
    public void calculateTotalIncome() {
        BigDecimal income = monthlyIncome != null ? monthlyIncome : BigDecimal.ZERO;
        BigDecimal other = otherIncome != null ? otherIncome : BigDecimal.ZERO;
        this.totalMonthlyIncome = income.add(other);
    }

    /**
     * Kiểm tra đơn có thể chỉnh sửa không
     */
    public boolean isEditable() {
        return status == ApplicationStatus.DRAFT;
    }

    /**
     * Kiểm tra đơn có thể nộp không
     */
    public boolean canBeSubmitted() {
        return status == ApplicationStatus.DRAFT &&
                requestedAmount != null &&
                requestedTenureMonths != null &&
                purpose != null && !purpose.trim().isEmpty();
    }

    /**
     * LTV ratio
     * */
    public double calculateLtvRatio() {
        BigDecimal result;
        if (Boolean.TRUE.equals(hasCollateral) && estimatedCollateralValue != null &&
                estimatedCollateralValue.compareTo(BigDecimal.ZERO) > 0) {
            result = requestedAmount.divide(estimatedCollateralValue, 4, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("100"))
                    .setScale(2, RoundingMode.HALF_UP);

        } else {
            result = new BigDecimal("100.00");
        }
        return result.doubleValue();
    }

    /**
     * Calculate annual income
     */
    public BigDecimal calculateAnnualIncome() {
        return totalMonthlyIncome.multiply(new BigDecimal(12));
    }

    /**
     * Kiểm tra đơn đã hết hạn chưa
     */
    public boolean isExpired() {
        return expiresAt != null && LocalDateTime.now().isAfter(expiresAt);
    }
}
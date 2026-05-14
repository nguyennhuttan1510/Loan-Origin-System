package com.example.Loan.loan.model;

import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.user.model.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entity đại diện cho khoản vay chính thức
 * Được tạo sau khi LoanApplication được phê duyệt
 */
@Entity
@Table(name = "loans", indexes = {
        @Index(name = "idx_loan_number", columnList = "loanNumber"),
        @Index(name = "idx_loan_borrower", columnList = "borrower_id"),
        @Index(name = "idx_loan_status", columnList = "status"),
        @Index(name = "idx_loan_disbursement_date", columnList = "disbursementDate"),
        @Index(name = "idx_loan_maturity_date", columnList = "maturityDate")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Số hiệu khoản vay duy nhất
     * VD: LN-2024-001234
     */
    @Column(nullable = false, unique = true, length = 50)
    private String loanNumber;

    // ==================== QUAN HỆ ====================

    /**
     * Người vay
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "borrower_id", nullable = false)
    private User borrower;

    /**
     * Sản phẩm vay
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_product_id", nullable = false)
    private LoanProduct loanProduct;

    /**
     * Đơn xin vay gốc
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_application_id")
    private Application loanApplication;

    /**
     * Người phê duyệt khoản vay
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by")
    private User approvedBy;

    /**
     * Người giải ngân
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "disbursed_by")
    private User disbursedBy;

    // ==================== THÔNG TIN SỐ TIỀN ====================

    /**
     * Số tiền vay được phê duyệt (VND)
     */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal approvedAmount;

    /**
     * Số tiền thực tế giải ngân (VND)
     * Có thể khác approvedAmount sau khi trừ các khoản phí
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal disbursedAmount;

    /**
     * Số tiền gốc ban đầu (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal principalAmount;

    /**
     * Tổng số tiền phải trả (gốc + lãi + phí) (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal totalRepaymentAmount;

    /**
     * Số dư nợ gốc còn lại (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal outstandingPrincipal;

    /**
     * Số dư nợ lãi còn lại (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal outstandingInterest;

    /**
     * Tổng số tiền đã trả (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal totalPaidAmount;

    /**
     * Số tiền gốc đã trả (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal paidPrincipal;

    /**
     * Số tiền lãi đã trả (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal paidInterest;

    /**
     * Tổng phí phạt đã phát sinh (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal totalPenaltyAmount;

    /**
     * Tổng phí đã thanh toán (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal totalFeesAmount;

    // ==================== LÃI SUẤT & KỲ HẠN ====================

    /**
     * Lãi suất áp dụng (% năm)
     */
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;

    /**
     * Kiểu lãi suất
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private LoanProduct.InterestRateType interestRateType;

    /**
     * Phương thức tính lãi
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private LoanProduct.InterestCalculationMethod interestCalculationMethod;

    /**
     * Kỳ hạn (tháng)
     */
    @Column(nullable = false)
    private Integer tenureMonths;

    /**
     * Tần suất trả nợ
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LoanProduct.RepaymentFrequency repaymentFrequency;

    /**
     * Số tiền trả đều hàng kỳ (EMI - Equated Monthly Installment) (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal emiAmount;

    /**
     * Tổng số kỳ thanh toán
     */
    private Integer totalInstallments;

    /**
     * Số kỳ đã thanh toán
     */
    private Integer paidInstallments;

    /**
     * Số kỳ còn lại
     */
    private Integer remainingInstallments;

    // ==================== PHÍ ====================

    /**
     * Phí xử lý (VND)
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal processingFee;

    /**
     * Phí hồ sơ (VND)
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal documentFee;

    /**
     * Phí bảo hiểm (VND)
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal insuranceFee;

    /**
     * Phí khác (VND)
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal otherFees;

    /**
     * Tổng phí ban đầu (VND)
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal totalUpfrontFees;

    // ==================== TRẠNG THÁI ====================

    /**
     * Trạng thái khoản vay
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private LoanStatus status;

    /**
     * Trạng thái thanh toán
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private PaymentStatus paymentStatus;

    /**
     * Số ngày quá hạn
     */
    private Integer daysOverdue = 0;

    /**
     * Số kỳ quá hạn
     */
    private Integer installmentsOverdue = 0;

    /**
     * Ngày bắt đầu quá hạn
     */
    private LocalDate overdueStartDate;

    // ==================== NGÀY THÁNG QUAN TRỌNG ====================

    /**
     * Ngày phê duyệt
     */
    @Column(nullable = false)
    private LocalDate approvalDate;

    /**
     * Ngày giải ngân
     */
    private LocalDate disbursementDate;

    /**
     * Ngày bắt đầu tính lãi
     */
    private LocalDate interestStartDate;

    /**
     * Ngày trả nợ đầu tiên
     */
    private LocalDate firstRepaymentDate;

    /**
     * Ngày trả nợ hàng kỳ (ngày trong tháng)
     * VD: 5 -> trả vào ngày 5 hàng tháng
     */
    private Integer repaymentDay;

    /**
     * Ngày đáo hạn (ngày kết thúc khoản vay)
     */
    private LocalDate maturityDate;

    /**
     * Ngày đóng khoản vay thực tế
     */
    private LocalDate closureDate;

    /**
     * Ngày trả nợ cuối cùng
     */
    private LocalDate lastPaymentDate;

    /**
     * Ngày kỳ thanh toán tiếp theo
     */
    private LocalDate nextPaymentDate;

    // ==================== THÔNG TIN PHÊ DUYỆT ====================

    /**
     * Ghi chú phê duyệt
     */
    @Column(columnDefinition = "TEXT")
    private String approvalNotes;

    /**
     * Điều kiện phê duyệt
     */
    @Column(columnDefinition = "TEXT")
    private String approvalConditions;

    /**
     * Lý do từ chối (nếu có)
     */
    @Column(columnDefinition = "TEXT")
    private String rejectionReason;

    // ==================== THÔNG TIN TÀI SẢN ĐẢM BẢO ====================

    /**
     * Có tài sản đảm bảo không
     */
    @Column(nullable = false)
    private Boolean hasCollateral = false;

    /**
     * Giá trị tài sản đảm bảo (VND)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal collateralValue;

    /**
     * Tỷ lệ LTV (Loan to Value) thực tế (%)
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal actualLtvRatio;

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

    // ==================== THỐNG KÊ ====================

    /**
     * Số lần trả muộn
     */
    private Integer latePaymentCount = 0;

    /**
     * Số lần trả trước hạn
     */
    private Integer prepaymentCount = 0;

    /**
     * Tỷ lệ hoàn thành thanh toán (%)
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal completionPercentage;

    // ==================== THÔNG TIN KHÁC ====================

    /**
     * Mục đích vay
     */
    @Column(columnDefinition = "TEXT")
    private String purpose;

    /**
     * Ghi chú nội bộ
     */
    @Column(columnDefinition = "TEXT")
    private String internalNotes;

    /**
     * Ghi chú từ người vay
     */
    @Column(columnDefinition = "TEXT")
    private String borrowerNotes;

    /**
     * Hợp đồng vay (file path hoặc URL)
     */
    @Column(length = 500)
    private String loanAgreementPath;

    /**
     * Ngày ký hợp đồng
     */
    private LocalDate agreementSignedDate;

    /**
     * Cho phép trả trước hạn
     */
    @Column(nullable = false)
    private Boolean prepaymentAllowed = true;

    /**
     * Đã tái cơ cấu chưa
     */
    @Column(nullable = false)
    private Boolean isRestructured = false;

    /**
     * Ngày tái cơ cấu
     */
    private LocalDate restructuredDate;

    /**
     * Lý do tái cơ cấu
     */
    @Column(columnDefinition = "TEXT")
    private String restructureReason;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    /**
     * Người tạo
     */
    @Column(updatable = false)
    private Long createdBy;

    /**
     * Người cập nhật
     */
    private Long updatedBy;

    // ==================== RELATIONSHIPS ====================

//    /**
//     * Danh sách tài sản đảm bảo
//     */
//    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    private Set<Collateral> collaterals = new HashSet<>();
//
//    /**
//     * Danh sách người bảo lãnh
//     */
//    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    private Set<Guarantor> guarantors = new HashSet<>();
//
//    /**
//     * Danh sách tài liệu
//     */
//    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    private Set<LoanDocument> documents = new HashSet<>();
//
//    /**
//     * Lịch sử trạng thái
//     */
//    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    @OrderBy("changedAt DESC")
//    private Set<LoanStatusHistory> statusHistory = new HashSet<>();

    // ==================== ENUMS ====================

    /**
     * Trạng thái khoản vay
     */
    @Getter
    public enum LoanStatus {
        APPROVED("Đã phê duyệt"),
        AWAITING_DISBURSEMENT("Chờ giải ngân"),
        DISBURSED("Đã giải ngân"),
        ACTIVE("Đang hoạt động"),
        CURRENT("Đúng hạn"),
        OVERDUE("Quá hạn"),
        DEFAULTED("Vỡ nợ"),
        RESTRUCTURED("Đã tái cơ cấu"),
        WRITTEN_OFF("Đã xóa nợ"),
        CLOSED("Đã đóng"),
        CANCELLED("Đã hủy"),
        SUSPENDED("Tạm ngưng");

        private final String vietnameseName;

        LoanStatus(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Trạng thái thanh toán
     */
    @Getter
    public enum PaymentStatus {
        UP_TO_DATE("Đúng hạn"),
        PARTIALLY_PAID("Thanh toán một phần"),
        LATE("Trả muộn"),
        VERY_LATE("Trả rất muộn"),
        IN_DEFAULT("Đang vỡ nợ"),
        PAID_OFF("Đã thanh toán hết");

        private final String vietnameseName;

        PaymentStatus(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    // ==================== HELPER METHODS ====================

    /**
     * Cập nhật số dư nợ còn lại
     */
    public void updateOutstandingBalance() {
        this.outstandingPrincipal = principalAmount
                .subtract(paidPrincipal != null ? paidPrincipal : BigDecimal.ZERO);

        this.outstandingInterest = totalRepaymentAmount
                .subtract(principalAmount)
                .subtract(paidInterest != null ? paidInterest : BigDecimal.ZERO);
    }

    /**
     * Cập nhật số kỳ còn lại
     */
    public void updateRemainingInstallments() {
        if (totalInstallments != null && paidInstallments != null) {
            this.remainingInstallments = totalInstallments - paidInstallments;
        }
    }

    /**
     * Cập nhật tỷ lệ hoàn thành
     */
    public void updateCompletionPercentage() {
        if (totalInstallments != null && totalInstallments > 0 && paidInstallments != null) {
            this.completionPercentage = new BigDecimal(paidInstallments)
                    .divide(new BigDecimal(totalInstallments), 4, BigDecimal.ROUND_HALF_UP)
                    .multiply(new BigDecimal("100"));
        }
    }

    /**
     * Kiểm tra khoản vay có đang hoạt động không
     */
    public boolean isActive() {
        return status == LoanStatus.ACTIVE ||
                status == LoanStatus.CURRENT ||
                status == LoanStatus.OVERDUE;
    }

    /**
     * Kiểm tra khoản vay có quá hạn không
     */
    public boolean isOverdue() {
        return daysOverdue != null && daysOverdue > 0;
    }

    /**
     * Kiểm tra khoản vay có đã đóng không
     */
    public boolean isClosed() {
        return status == LoanStatus.CLOSED ||
                status == LoanStatus.WRITTEN_OFF ||
                status == LoanStatus.CANCELLED;
    }

    /**
     * Kiểm tra có thể trả trước hạn không
     */
    public boolean canPrepay() {
        return prepaymentAllowed && isActive() && !isOverdue();
    }

    /**
     * Tính tổng số tiền còn phải trả
     */
    public BigDecimal getTotalOutstanding() {
        BigDecimal principal = outstandingPrincipal != null ? outstandingPrincipal : BigDecimal.ZERO;
        BigDecimal interest = outstandingInterest != null ? outstandingInterest : BigDecimal.ZERO;
        BigDecimal penalty = totalPenaltyAmount != null ? totalPenaltyAmount : BigDecimal.ZERO;
        return principal.add(interest).add(penalty);
    }
}
package com.example.Loan.product.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Entity đại diện cho các sản phẩm cho vay
 * Định nghĩa các thông số và điều kiện cho từng loại sản phẩm vay
 */
@Entity
@Table(name = "loan_products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Mã sản phẩm duy nhất
     * VD: PL-001, HL-002, BL-003
     */
    @Column(nullable = false, unique = true, length = 50)
    private String productCode;

    /**
     * Tên sản phẩm
     * VD: "Vay tiêu dùng cá nhân", "Vay mua nhà"
     */
    @Column(nullable = false, length = 200)
    private String productName;

    /**
     * Mô tả chi tiết sản phẩm
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Loại sản phẩm vay
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private LoanType loanType;

    // ==================== THÔNG SỐ SỐ TIỀN VAY ====================

    /**
     * Số tiền vay tối thiểu (VND)
     */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal minLoanAmount;

    /**
     * Số tiền vay tối đa (VND)
     */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal maxLoanAmount;

    /**
     * Bội số cho vay (số tiền vay phải là bội số của giá trị này)
     * VD: 1000000 -> số tiền vay phải chia hết cho 1 triệu
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal loanAmountMultiple;

    // ==================== THÔNG SỐ LÃI SUẤT ====================

    /**
     * Lãi suất tối thiểu (% năm)
     */
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal minInterestRate;

    /**
     * Lãi suất tối đa (% năm)
     */
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal maxInterestRate;

    /**
     * Lãi suất mặc định (% năm)
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal defaultInterestRate;

    /**
     * Kiểu lãi suất
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private InterestRateType interestRateType;

    /**
     * Phương thức tính lãi
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private InterestCalculationMethod interestCalculationMethod;

    // ==================== THÔNG SỐ KỲ HẠN ====================

    /**
     * Kỳ hạn tối thiểu (tháng)
     */
    @Column(nullable = false)
    private Integer minTenureMonths;

    /**
     * Kỳ hạn tối đa (tháng)
     */
    @Column(nullable = false)
    private Integer maxTenureMonths;

    /**
     * Kỳ hạn mặc định (tháng)
     */
    private Integer defaultTenureMonths;

    /**
     * Tần suất trả nợ mặc định
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private RepaymentFrequency defaultRepaymentFrequency;

    // ==================== PHÍ ====================

    /**
     * Phí xử lý (% trên số tiền vay)
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal processingFeePercent;

    /**
     * Phí xử lý cố định (VND)
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal processingFeeFixed;

    /**
     * Phí phạt thanh toán chậm (% trên số tiền quá hạn mỗi ngày)
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal lateFeePercent;

    /**
     * Phí trả trước hạn (% trên số tiền trả trước)
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal prepaymentFeePercent;

    /**
     * Cho phép trả trước hạn
     */
    @Column(nullable = false)
    private Boolean allowPrepayment = true;

    /**
     * Phí hồ sơ (VND)
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal documentFee;

    /**
     * Phí bảo hiểm (% trên số tiền vay)
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal insuranceFeePercent;

    // ==================== YÊU CẦU ====================

    /**
     * Yêu cầu tài sản đảm bảo
     */
    @Column(nullable = false)
    private Boolean collateralRequired = false;

    /**
     * Loại tài sản đảm bảo được chấp nhận (JSON array)
     * VD: ["REAL_ESTATE", "VEHICLE", "GOLD"]
     */
    @Column(columnDefinition = "TEXT")
    private String acceptedCollateralTypes;

    /**
     * Tỷ lệ LTV tối đa (Loan to Value %)
     * VD: 80 -> Cho vay tối đa 80% giá trị tài sản
     */
    @Column(precision = 5, scale = 2)
    private BigDecimal maxLtvRatio;

    /**
     * Yêu cầu người bảo lãnh
     */
    @Column(nullable = false)
    private Boolean guarantorRequired = false;

    /**
     * Số lượng người bảo lãnh tối thiểu
     */
    private Integer minGuarantorsRequired;

    /**
     * Số lượng người bảo lãnh tối đa
     */
    private Integer maxGuarantorsAllowed;

    /**
     * Thu nhập tối thiểu yêu cầu (VND/tháng)
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal minIncomeRequired;

    /**
     * Điểm tín dụng tối thiểu yêu cầu
     */
    private Integer minCreditScore;

    /**
     * Độ tuổi tối thiểu
     */
    private Integer minAge;

    /**
     * Độ tuổi tối đa
     */
    private Integer maxAge;

    /**
     * Thời gian công việc tối thiểu (tháng)
     */
    private Integer minEmploymentMonths;

    /**
     * Yêu cầu xác minh thu nhập
     */
    @Column(nullable = false)
    private Boolean incomeVerificationRequired = true;

    /**
     * Các tài liệu bắt buộc (JSON array)
     */
    @Column(columnDefinition = "TEXT")
    private String requiredDocuments;

    // ==================== THÔNG TIN KHÁC ====================

    /**
     * Ưu tiên hiển thị (số càng cao càng ưu tiên)
     */
    private Integer displayPriority = 0;

    /**
     * Trạng thái sản phẩm
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductStatus status = ProductStatus.ACTIVE;

    /**
     * Ngày có hiệu lực
     */
    private LocalDateTime effectiveFrom;

    /**
     * Ngày hết hiệu lực
     */
    private LocalDateTime effectiveTo;

    /**
     * Số lượng khoản vay tối đa mỗi khách hàng có thể có đồng thời
     */
    private Integer maxActiveLoansPerCustomer = 1;

    /**
     * Ghi chú nội bộ
     */
    @Column(columnDefinition = "TEXT")
    private String internalNotes;

    /**
     * Điều khoản và điều kiện
     */
    @Column(columnDefinition = "TEXT")
    private String termsAndConditions;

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

    /**
     * Danh sách các đơn xin vay sử dụng sản phẩm này
     */
//    @OneToMany(mappedBy = "loanProduct", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private Set<LoanApplication> loanApplications = new HashSet<>();
//
//    /**
//     * Danh sách các khoản vay sử dụng sản phẩm này
//     */
//    @OneToMany(mappedBy = "loanProduct", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private Set<Loan> loans = new HashSet<>();

    // ==================== ENUMS ====================

    /**
     * Loại sản phẩm vay
     */
    @Getter
    public enum LoanType {
        PERSONAL_LOAN("Vay tiêu dùng cá nhân"),
        HOME_LOAN("Vay mua nhà"),
        CAR_LOAN("Vay mua xe ô tô"),
        MOTORCYCLE_LOAN("Vay mua xe máy"),
        EDUCATION_LOAN("Vay học tập"),
        BUSINESS_LOAN("Vay kinh doanh SME"),
        CREDIT_CARD("Thẻ tín dụng"),
        PAYDAY_LOAN("Vay ngắn hạn/Payday"),
        MORTGAGE("Thế chấp bất động sản"),
        GOLD_LOAN("Vay vàng"),
        INVOICE_FINANCING("Tài trợ hóa đơn"),
        WORKING_CAPITAL("Vốn lưu động"),
        AGRICULTURAL_LOAN("Vay nông nghiệp"),
        P2P_LOAN("Vay ngang hàng P2P"),
        MICROFINANCE("Tài chính vi mô"),
        OVERDRAFT("Thấu chi"),
        RENOVATION_LOAN("Vay sửa chữa nhà"),
        MEDICAL_LOAN("Vay y tế"),
        TRAVEL_LOAN("Vay du lịch"),
        WEDDING_LOAN("Vay cưới hỏi");

        private final String vietnameseName;

        LoanType(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Kiểu lãi suất
     */
    @Getter
    public enum InterestRateType {
        FIXED("Lãi suất cố định"),
        FLOATING("Lãi suất thả nổi"),
        HYBRID("Lãi suất hỗn hợp");

        private final String vietnameseName;

        InterestRateType(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Phương thức tính lãi
     */
    @Getter
    public enum InterestCalculationMethod {
        FLAT_RATE("Lãi suất cố định trên gốc ban đầu"),
        REDUCING_BALANCE("Lãi suất giảm dần trên số dư nợ"),
        SIMPLE_INTEREST("Lãi đơn"),
        COMPOUND_INTEREST("Lãi kép");

        private final String vietnameseName;

        InterestCalculationMethod(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Tần suất trả nợ
     */
    @Getter
    public enum RepaymentFrequency {
        DAILY("Hàng ngày"),
        WEEKLY("Hàng tuần"),
        BIWEEKLY("2 tuần/lần"),
        MONTHLY("Hàng tháng"),
        QUARTERLY("Hàng quý"),
        SEMI_ANNUALLY("6 tháng/lần"),
        ANNUALLY("Hàng năm"),
        BULLET("Trả một lần cuối kỳ");

        private final String vietnameseName;

        RepaymentFrequency(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    /**
     * Trạng thái sản phẩm
     */
    @Getter
    public enum ProductStatus {
        DRAFT("Bản thảo"),
        ACTIVE("Đang hoạt động"),
        INACTIVE("Tạm ngưng"),
        DISCONTINUED("Ngừng cung cấp"),
        ARCHIVED("Đã lưu trữ");

        private final String vietnameseName;

        ProductStatus(String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    // ==================== HELPER METHODS ====================

    /**
     * Kiểm tra số tiền vay có hợp lệ không
     */
    public boolean isValidLoanAmount(BigDecimal amount) {
        if (amount == null) return false;
        if (amount.compareTo(minLoanAmount) < 0) return false;
        if (amount.compareTo(maxLoanAmount) > 0) return false;

        if (loanAmountMultiple != null && loanAmountMultiple.compareTo(BigDecimal.ZERO) > 0) {
            return amount.remainder(loanAmountMultiple).compareTo(BigDecimal.ZERO) == 0;
        }

        return true;
    }

    /**
     * Kiểm tra lãi suất có hợp lệ không
     */
    public boolean isValidInterest(BigDecimal interest) {
        if (interest == null) return false;
        if (interest.compareTo(minInterestRate) < 0) return false;
        if (interest.compareTo(maxInterestRate) > 0) return false;

        return true;
    }

    /**
     * Kiểm tra kỳ hạn có hợp lệ không
     */
    public boolean isValidTenure(Integer tenureMonths) {
        if (tenureMonths == null) return false;
        return tenureMonths >= minTenureMonths && tenureMonths <= maxTenureMonths;
    }

    /**
     * Kiểm tra sản phẩm có đang hoạt động không
     */
    public boolean isActive() {
        if (status != ProductStatus.ACTIVE) return false;

        LocalDateTime now = LocalDateTime.now();
        if (effectiveFrom != null && now.isBefore(effectiveFrom)) return false;
        if (effectiveTo != null && now.isAfter(effectiveTo)) return false;

        return true;
    }
}
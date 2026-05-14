package com.example.Loan.loan.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class UpdateApplicationCICInfo {

    @Min(value = 300, message = "CIC Score tối thiểu là 300")
    @Max(value = 900, message = "CIC Score tối đa là 900")
    private Integer cicScore;

    @Min(value = 0, message = "Số năm lịch sử tín dụng không được âm")
    @Max(value = 50, message = "Số năm lịch sử tín dụng tối đa là 50")
    private Integer creditHistoryYears;

    @Min(value = 0, message = "Tổng số khoản vay không được âm")
    @Max(value = 100, message = "Tổng số khoản vay tối đa là 100")
    private Integer totalLoansCount = 0;

    @Min(value = 0, message = "Số khoản vay đã đóng không được âm")
    private Integer closedLoansCount = 0;

    @Min(value = 0, message = "Số khoản vay đang hoạt động không được âm")
    @Max(value = 50, message = "Số khoản vay đang hoạt động tối đa là 50")
    private Integer activeLoansCount = 0;

    @Min(value = 0, message = "Số lần trả muộn không được âm")
    private Integer latePaymentCount = 0;

    @Min(value = 0, message = "Số ngày trễ hạn tối đa không được âm")
    @Max(value = 365, message = "Số ngày trễ hạn tối đa là 365 ngày")
    private Integer maxDaysLate = 0;

    @NotNull(message = "Thông tin lịch sử vỡ nợ không được để trống")
    private Boolean hasDefaultHistory = false;

    @DecimalMin(value = "0.00", message = "Tỷ lệ trả đúng hạn không được âm")
    @DecimalMax(value = "100.00", message = "Tỷ lệ trả đúng hạn không được vượt quá 100%")
    @Digits(integer = 3, fraction = 2, message = "Tỷ lệ trả đúng hạn không hợp lệ")
    private BigDecimal onTimePaymentPercentage = new BigDecimal("100.00");

    @DecimalMin(value = "0.00", message = "Tổng hạn mức tín dụng không được âm")
    @Digits(integer = 15, fraction = 2, message = "Tổng hạn mức tín dụng không hợp lệ")
    private BigDecimal totalCreditLimit;

    @DecimalMin(value = "0.00", message = "Tổng nợ hiện tại không được âm")
    @Digits(integer = 15, fraction = 2, message = "Tổng nợ hiện tại không hợp lệ")
    private BigDecimal totalDebtOutstanding;

    @DecimalMin(value = "0.00", message = "Tỷ lệ sử dụng tín dụng không được âm")
    @DecimalMax(value = "200.00", message = "Tỷ lệ sử dụng tín dụng không được vượt quá 200%")
    @Digits(integer = 3, fraction = 2, message = "Tỷ lệ sử dụng tín dụng không hợp lệ")
    private BigDecimal creditUtilizationRatio;

    @Min(value = 0, message = "Số lần tra cứu tín dụng không được âm")
    @Max(value = 50, message = "Số lần tra cứu tín dụng trong 6 tháng tối đa là 50")
    private Integer inquiriesLast6Months = 0;

    // Custom validation
    @AssertTrue(message = "Số khoản vay đã đóng + đang hoạt động không được vượt quá tổng số khoản vay")
    public boolean isLoanCountsValid() {
        if (totalLoansCount != null && closedLoansCount != null && activeLoansCount != null) {
            return (closedLoansCount + activeLoansCount) <= totalLoansCount;
        }
        return true;
    }

    @AssertTrue(message = "Nếu có lịch sử vỡ nợ, số lần trả muộn phải > 0")
    public boolean isDefaultHistoryConsistent() {
        if (Boolean.TRUE.equals(hasDefaultHistory)) {
            return latePaymentCount != null && latePaymentCount > 0;
        }
        return true;
    }

    @AssertTrue(message = "Nợ hiện tại không được vượt quá hạn mức tín dụng (nếu có hạn mức)")
    public boolean isDebtWithinLimit() {
        if (totalCreditLimit != null && totalDebtOutstanding != null &&
                totalCreditLimit.compareTo(BigDecimal.ZERO) > 0) {
            // Allow up to 120% for temporary over-limit situations
            BigDecimal maxAllowed = totalCreditLimit.multiply(new BigDecimal("1.2"));
            return totalDebtOutstanding.compareTo(maxAllowed) <= 0;
        }
        return true;
    }

}

package com.example.Loan.loan.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class UpdateApplicationFinanceInfo {
    @NotNull(message = "Thu nhập hàng tháng không được để trống")
    @DecimalMin(value = "0.00", message = "Thu nhập hàng tháng không được âm")
    @DecimalMax(value = "10000000000.00", message = "Thu nhập hàng tháng tối đa 10 tỷ VND")
    @Digits(integer = 15, fraction = 2, message = "Thu nhập không hợp lệ")
    private BigDecimal monthlyIncome;

    @DecimalMin(value = "0.00", message = "Thu nhập khác không được âm")
    @DecimalMax(value = "10000000000.00", message = "Thu nhập khác tối đa 10 tỷ VND")
    @Digits(integer = 15, fraction = 2, message = "Thu nhập khác không hợp lệ")
    private BigDecimal otherIncome;

    @Size(max = 500, message = "Nguồn thu nhập khác tối đa 500 ký tự")
    private String otherIncomeSource;

    @DecimalMin(value = "0.00", message = "Thu nhập kinh doanh không được âm")
    @DecimalMax(value = "10000000000.00", message = "Thu nhập kinh doanh tối đa 10 tỷ VND")
    @Digits(integer = 15, fraction = 2, message = "Thu nhập kinh doanh không hợp lệ")
    private BigDecimal businessIncome;

    @DecimalMin(value = "0.00", message = "Thu nhập cho thuê không được âm")
    @DecimalMax(value = "10000000000.00", message = "Thu nhập cho thuê tối đa 10 tỷ VND")
    @Digits(integer = 15, fraction = 2, message = "Thu nhập cho thuê không hợp lệ")
    private BigDecimal rentalIncome;

    @DecimalMin(value = "0.00", message = "Chi tiêu hàng tháng không được âm")
    @Digits(integer = 15, fraction = 2, message = "Chi tiêu không hợp lệ")
    private BigDecimal monthlyExpenses;

    @Size(max = 10000, message = "Chi tiết chi tiêu tối đa 10000 ký tự")
    private String expensesBreakdown;

    @DecimalMin(value = "0.00", message = "Nợ hiện tại không được âm")
    @Digits(integer = 15, fraction = 2, message = "Nợ hiện tại không hợp lệ")
    private BigDecimal existingDebts;

    @Size(max = 10000, message = "Chi tiết nợ tối đa 10000 ký tự")
    private String debtsDetails;

    @DecimalMin(value = "0.00", message = "Trả nợ hàng tháng không được âm")
    @Digits(integer = 15, fraction = 2, message = "Trả nợ hàng tháng không hợp lệ")
    private BigDecimal monthlyDebtPayments;

    @NotNull(message = "Thông tin tài sản thế chấp không được để trống")
    private Boolean hasCollateral = false;

    @Size(max = 10000, message = "Mô tả tài sản thế chấp tối đa 10000 ký tự")
    private String collateralDescription;

    @DecimalMin(value = "0.00", message = "Giá trị tài sản thế chấp không được âm")
    @Digits(integer = 15, fraction = 2, message = "Giá trị tài sản thế chấp không hợp lệ")
    private BigDecimal estimatedCollateralValue;

    // Custom validation
    @AssertTrue(message = "Nếu có thu nhập khác, phải cung cấp nguồn thu nhập")
    public boolean isOtherIncomeValid() {
        if (otherIncome != null && otherIncome.compareTo(BigDecimal.ZERO) > 0) {
            return otherIncomeSource != null && !otherIncomeSource.trim().isEmpty();
        }
        return true;
    }

    @AssertTrue(message = "Nếu có tài sản thế chấp, phải cung cấp mô tả và giá trị")
    public boolean isCollateralValid() {
        if (Boolean.TRUE.equals(hasCollateral)) {
            return collateralDescription != null &&
                    !collateralDescription.trim().isEmpty() &&
                    estimatedCollateralValue != null &&
                    estimatedCollateralValue.compareTo(BigDecimal.ZERO) > 0;
        }
        return true;
    }

    @AssertTrue(message = "Trả nợ hàng tháng không được vượt quá thu nhập")
    public boolean isDebtPaymentValid() {
        if (monthlyDebtPayments != null && monthlyIncome != null) {
            BigDecimal totalIncome = monthlyIncome;
            if (otherIncome != null) {
                totalIncome = totalIncome.add(otherIncome);
            }
            // DTI should not exceed 100%
            return monthlyDebtPayments.compareTo(totalIncome) <= 0;
        }
        return true;
    }
}

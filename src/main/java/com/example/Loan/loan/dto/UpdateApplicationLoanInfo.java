package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import com.example.Loan.product.models.LoanProduct;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class UpdateApplicationLoanInfo {
    @NotNull(message = "Số tiền vay không được để trống")
    @DecimalMin(value = "1000000", message = "Số tiền vay tối thiểu là 1,000,000 VND")
    @DecimalMax(value = "5000000000", message = "Số tiền vay tối đa là 5,000,000,000 VND")
    @Digits(integer = 15, fraction = 2, message = "Số tiền vay không hợp lệ")
    private BigDecimal requestedAmount;

    @NotNull(message = "Kỳ hạn vay không được để trống")
    @Min(value = 1, message = "Kỳ hạn vay tối thiểu là 1 tháng")
    @Max(value = 360, message = "Kỳ hạn vay tối đa là 360 tháng (30 năm)")
    private Integer requestedTenureMonths;

    @NotNull(message = "Tần suất trả nợ không được để trống")
    private LoanProduct.RepaymentFrequency requestedRepaymentFrequency;

    @NotBlank(message = "Mục đích vay không được để trống")
    @Size(min = 10, max = 5000, message = "Mục đích vay phải từ 10-5000 ký tự")
    private String purpose;

    @NotBlank(message = "Chi tiết mục đích vay không được để trống")
    @Size(min = 20, max = 10000, message = "Chi tiết mục đích vay phải từ 20-10000 ký tự")
    private String purposeDetails;

    // ── FE-only loan fields ──────────────────────────────────────────────────────

    private Application.LoanMethod loanMethod;

    @Size(max = 500, message = "Nguồn trả nợ tối đa 500 ký tự")
    private String repaymentSource;

    private LoanProduct.RepaymentFrequency principalRepaymentPeriod;

    private LoanProduct.RepaymentFrequency interestRepaymentPeriod;

    private Application.PrincipalRepaymentMethod principalRepaymentMethod;

    @Size(max = 50, message = "Số tài khoản trả nợ tối đa 50 ký tự")
    private String repaymentAccountNumber;

    private Application.CollateralType collateralType;

    private Application.CollateralOwnerType collateralOwnerType;

    private Application.InsurancePackage insurancePackage;

    private Application.InsurancePaymentMethod insurancePaymentMethod;

    // ── Product lookup ────────────────────────────────────────────────────────────
    @Size(max = 200, message = "Tên sản phẩm tối đa 200 ký tự")
    private String loanProduct;   // matches LoanProduct.productName for lookup

}

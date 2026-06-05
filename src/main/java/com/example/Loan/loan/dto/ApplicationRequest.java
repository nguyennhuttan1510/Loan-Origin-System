package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ApplicationRequest {
    /*
     * thông tin vay
     * */
    @NotBlank(message = "Tên sản phẩm là bắt buộc")
    @Size(max = 200)
    private String productName;

    @NotNull(message = "số tiền yêu cầu là bắt buộc")
    private BigDecimal requestAmount;

    @NotNull(message = "kỳ hạn yên cầu là bắt buộc")
    private Integer requestedTenureMonths;

    @NotNull(message = "mục đích là bắt buộc")
    private String purpose;

    @NotNull(message = "hasCollateral là bắt buộc")
    private Boolean hasCollateral;

    @NotNull(message = "hasGuarantor là bắt buộc")
    private Boolean hasGuarantor;

    @NotNull(message = "Ngày sinh là bắt buộc")
    private String dateOfBirth;

    private Application.ApplicationStatus status = Application.ApplicationStatus.DRAFT;

    /*
    * thông tin người dùng
    * */

    @Valid
    private CustomerInfo user;
}

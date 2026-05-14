package com.example.Loan.loan.dto;

import com.example.Loan.user.dto.UserRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PosApplicationRequest {

    @NotNull(message = "ID sản phẩm là bắt buộc")
    private Long productId;

    @NotNull(message = "Số tiền yêu cầu là bắt buộc")
    private BigDecimal requestAmount;

    @NotNull(message = "Kỳ hạn yêu cầu là bắt buộc")
    private Integer requestedTenureMonths;

    @NotNull(message = "Mục đích vay là bắt buộc")
    private String purpose;

    @NotNull(message = "hasCollateral là bắt buộc")
    private Boolean hasCollateral;

    @NotNull(message = "hasGuarantor là bắt buộc")
    private Boolean hasGuarantor;

    @NotNull(message = "Ngày sinh là bắt buộc")
    private String dateOfBirth;

    @Valid
    @NotNull(message = "Thông tin khách hàng là bắt buộc")
    private UserRequest customer;

    @NotNull(message = "Mã POS terminal là bắt buộc")
    private String posTerminalId;
}

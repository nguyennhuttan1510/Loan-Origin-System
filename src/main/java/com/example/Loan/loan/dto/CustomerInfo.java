package com.example.Loan.loan.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Inline customer fields used when creating a loan application on behalf of a customer
 * (staff-initiated, POS, or legacy self-service flows).
 */
@Data
public class CustomerInfo {

    @NotNull(message = "tên khách là bắt buộc")
    private String customerName;

    @NotNull(message = "số điện thoại là bắt buộc")
    private String phoneNumber;

    @NotNull(message = "quốc tịch là bắt buộc")
    private String national;

    @NotNull(message = "mã số quốc tịch là bắt buộc")
    private String nationalId;
}

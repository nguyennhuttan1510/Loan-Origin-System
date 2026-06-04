package com.example.Loan.loan.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class UpdateApplicationRelationshipInfo {

    // ── Emergency contact bổ sung ────────────────────────────────────────────────

    @Size(max = 500, message = "Địa chỉ người liên hệ khẩn cấp tối đa 500 ký tự")
    private String emergencyContactAddress;

    // ── Người tham chiếu 2 ───────────────────────────────────────────────────────

    @Size(max = 100, message = "Họ tên người tham chiếu 2 tối đa 100 ký tự")
    private String referenceName2;

    @Pattern(regexp = "^((\\+84|0)[0-9]{9,10})?$", message = "Số điện thoại người tham chiếu 2 không hợp lệ")
    private String referencePhone2;

    @Size(max = 50, message = "Quan hệ người tham chiếu 2 tối đa 50 ký tự")
    private String referenceRelation2;

    // ── Thông tin khách hàng hiện hữu ────────────────────────────────────────────

    @Size(max = 10, message = "existingCustomer tối đa 10 ký tự")
    private String existingCustomer;

    @Size(max = 50, message = "Số tài khoản tối đa 50 ký tự")
    private String accountNumber;

    // ── Người đồng trả nợ (denormalized) ─────────────────────────────────────────

    @Size(max = 200, message = "Họ tên người đồng trả nợ tối đa 200 ký tự")
    private String coborrowerName;

    @PastOrPresent(message = "Ngày sinh người đồng trả nợ không được là tương lai")
    private LocalDate coborrowerDateOfBirth;

    @Size(max = 10)
    private String coborrowerGender;

    @Pattern(regexp = "^(\\d{9}|\\d{12})?$", message = "CMND người đồng trả nợ phải là 9 hoặc 12 chữ số")
    private String coborrowerIdNumber;

    @PastOrPresent(message = "Ngày cấp CMND người đồng trả nợ không được là tương lai")
    private LocalDate coborrowerIdIssueDate;

    @Size(max = 200, message = "Nơi cấp CMND người đồng trả nợ tối đa 200 ký tự")
    private String coborrowerIdIssuePlace;

    @Size(max = 500, message = "Địa chỉ người đồng trả nợ tối đa 500 ký tự")
    private String coborrowerCurrentAddress;

    @Pattern(regexp = "^((\\+84|0)[0-9]{9,10})?$", message = "Điện thoại người đồng trả nợ không hợp lệ")
    private String coborrowerMobilePhone;

    @DecimalMin(value = "0.00", message = "Thu nhập người đồng trả nợ không được âm")
    @Digits(integer = 15, fraction = 2, message = "Thu nhập người đồng trả nợ không hợp lệ")
    private BigDecimal coborrowerMonthlyIncome;
}

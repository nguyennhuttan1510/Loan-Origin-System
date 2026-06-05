package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;


@Data
public class UpdateApplicationCustomerInfo {

    @NotNull(message = "Ngày sinh không được để trống")
    @Past(message = "Ngày sinh phải là ngày trong quá khứ")
    private LocalDate dateOfBirth;

    @Pattern(regexp = "^(MALE|FEMALE|OTHER)$", message = "Giới tính phải là MALE, FEMALE hoặc OTHER")
    private Application.Gender gender;

    @NotNull(message = "Tình trạng hôn nhân không được để trống")
    private Application.MaritalStatus maritalStatus;

    @Min(value = 0, message = "Số người phụ thuộc không được âm")
    @Max(value = 20, message = "Số người phụ thuộc tối đa là 20")
    private Integer numberOfDependents = 0;

    @NotNull(message = "Trình độ học vấn không được để trống")
    private Application.EducationLevel educationLevel;

    @NotNull(message = "Loại nhà ở không được để trống")
    private Application.ResidenceType residenceType;

    @Min(value = 0, message = "Thời gian ở địa chỉ hiện tại không được âm")
    @Max(value = 1200, message = "Thời gian ở địa chỉ hiện tại tối đa 1200 tháng (100 năm)")
    private Integer residenceDurationMonths;

    @NotBlank(message = "Địa chỉ thường trú không được để trống")
    @Size(max = 500, message = "Địa chỉ thường trú tối đa 500 ký tự")
    private String permanentAddress;

    @NotBlank(message = "Địa chỉ hiện tại không được để trống")
    @Size(max = 500, message = "Địa chỉ hiện tại tối đa 500 ký tự")
    private String currentAddress;

    @NotBlank(message = "Số điện thoại khẩn cấp không được để trống")
    @Pattern(regexp = "^(\\+84|0)[0-9]{9,10}$", message = "Số điện thoại không hợp lệ (VD: 0912345678 hoặc +84912345678)")
    private String emergencyContactPhone;

    @NotBlank(message = "Tên người liên hệ khẩn cấp không được để trống")
    @Size(min = 2, max = 100, message = "Tên người liên hệ khẩn cấp phải từ 2-100 ký tự")
    private String emergencyContactName;

    @NotBlank(message = "Quan hệ với người liên hệ khẩn cấp không được để trống")
    @Size(max = 50, message = "Quan hệ với người liên hệ khẩn cấp tối đa 50 ký tự")
    private String emergencyContactRelationship;

    // ── Step 1: Thông tin CMND & liên lạc bổ sung ──────────────────────────────

    @PastOrPresent(message = "Ngày cấp CMND không được là ngày tương lai")
    private LocalDate nationalIdIssueDate;

    @Size(max = 200, message = "Nơi cấp CMND tối đa 200 ký tự")
    private String nationalIdIssuePlace;

    @Size(max = 20)
    @Pattern(regexp = "^(\\d{10,11})?$", message = "Điện thoại cố định không hợp lệ")
    private String landlinePhone;

    @Size(max = 20, message = "Số CMND/CCCD tối đa 20 ký tự")
    private String nationalId;

    @Pattern(regexp = "^(\\+84|0)[0-9]{9,10}$", message = "Số điện thoại không hợp lệ")
    private String phoneNumber;

    private Application.HasRelationship hasRelationship;

    // ── Step 4: Thành phần địa chỉ bổ sung ─────────────────────────────────────

    @Size(max = 500, message = "Địa chỉ bổ sung tối đa 500 ký tự")
    private String addressLine2;

    @Size(max = 100, message = "Quận/Huyện tối đa 100 ký tự")
    private String city;

    @Size(max = 100, message = "Tỉnh/Thành phố tối đa 100 ký tự")
    private String state;

    @Size(max = 10)
    @Pattern(regexp = "^(\\d{5,6})?$", message = "Mã bưu chính phải là 5-6 chữ số")
    private String postalCode;

    @Size(max = 50, message = "Quốc gia tối đa 50 ký tự")
    private String country;
}

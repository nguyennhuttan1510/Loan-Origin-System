package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;


@Data
public class UpdateApplicationCustomerInfo {

    @NotNull(message = "Tuổi không được để trống")
    @Min(value = 18, message = "Tuổi tối thiểu là 18")
    @Max(value = 70, message = "Tuổi tối đa là 70")
    private Integer age;

    @Pattern(regexp = "^(MALE|FEMALE|OTHER)$", message = "Giới tính phải là MALE, FEMALE hoặc OTHER")
    private String gender;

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
}

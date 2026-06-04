package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;


@Data
public class UpdateApplicationJobInfo {

    @NotNull(message = "Loại hình việc làm không được để trống")
    private Application.EmploymentType employmentType;

    @NotBlank(message = "Tên công ty không được để trống")
    @Size(max = 200, message = "Tên công ty tối đa 200 ký tự")
    private String employerName;

    @Size(max = 500, message = "Địa chỉ công ty tối đa 500 ký tự")
    private String employerAddress;

    @Pattern(regexp = "^(\\d{9,11})?$", message = "Điện thoại cơ quan không hợp lệ")
    @Size(max = 20)
    private String employerPhone;

    @Size(max = 100, message = "Ngành nghề tối đa 100 ký tự")
    private String industry;

    @Size(max = 100, message = "Chức vụ tối đa 100 ký tự")
    private String jobTitle;

    @Min(value = 0, message = "Thời gian làm việc không được âm")
    @Max(value = 600, message = "Thời gian làm việc tối đa 600 tháng (50 năm)")
    private Integer employmentDurationMonths;

    @PastOrPresent(message = "Ngày bắt đầu làm việc không được là tương lai")
    private LocalDate employmentStartDate;

    private Application.ContractType contractType;

    // Custom validation
    public boolean isValid() {
        // If SELF_EMPLOYED, employer name can be shop/business name
        // If RETIRED/UNEMPLOYED, employment info might be optional
        if (employmentType == Application.EmploymentType.UNEMPLOYED ||
                employmentType == Application.EmploymentType.STUDENT) {
            return true; // Less strict validation
        }
        return employerName != null && !employerName.trim().isEmpty();
    }

}

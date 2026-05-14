package com.example.Loan.user.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class UpdateStaffRequest {
    @NotNull(message = "tên nhân viên là bắt buộc", groups = {CreateGroup.class})
    private String customerName;

    @NotNull(message = "số điện thoại là bắt buộc", groups = {CreateGroup.class})
    private String phoneNumber;

    @NotNull(message = "quốc tịch là bắt buộc", groups = {CreateGroup.class})
    private String national;

    @NotNull(message = "mã số quốc tịch là bắt buộc", groups = {CreateGroup.class})
    private String nationalId;

    private Boolean active;

    private List<Long> roles;

    public interface CreateGroup {}
    public interface UpdateGroup {}
}

package com.example.Loan.user.dto;

import com.example.Loan.authentication.dto.AuthenticationRequest;
import com.example.Loan.authentication.model.Role;
import com.example.Loan.user.model.User;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
public class UserRequest {
    @NotNull(message = "tên khách là bắt buộc")
    private String customerName;

    @NotNull(message = "số điện thoại là bắt buộc")
    private String phoneNumber;

    @NotNull(message = "quốc tịch là bắt buộc")
    private String national;

    @NotNull(message = "mã số quốc tịch là bắt buộc")
    private String nationalId;

    @NotNull(message = "loại người dùng là bắt buộc")
    private User.UserType type = User.UserType.CLIENT;

    private List<Long> roles;
}

package com.example.Loan.user.controller;

import com.example.Loan.core.exception.BadRequestException;
import com.example.Loan.user.dto.StaffDetailResponse;
import com.example.Loan.user.dto.UpdateStaffRequest;
import com.example.Loan.user.dto.StaffResponse;
import com.example.Loan.user.mapper.UserMapper;
import com.example.Loan.user.service.UserService;
import com.example.Loan.utils.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class StaffController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/staffs")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN', 'RISK_MANAGER', 'OPERATION_MANAGER', 'CREDIT_MANAGER', 'SALES_MANAGER')")
    public ResponseEntity<ApiResponse<List<StaffResponse>>> getStaffs(Authentication authentication) throws BadRequestException {
        return ResponseEntity.ok().body(new ApiResponse<>(true, "get staffs success", null, userMapper.toListStaffDto(userService.getStaffs(authentication))));
    }

    @GetMapping("/staff/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN', 'RISK_MANAGER', 'OPERATION_MANAGER', 'CREDIT_MANAGER', 'SALES_MANAGER')" +
            " and hasPermission(#id, 'USER', 'view')")
    public ResponseEntity<ApiResponse<StaffDetailResponse>> getStaffs(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok().body(new ApiResponse<>(true, "get staff success", null, userMapper.toStaffDetailDto(userService.getUser(id))));
    }

    @PatchMapping("/staff/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN', 'RISK_MANAGER', 'OPERATION_MANAGER', 'CREDIT_MANAGER', 'SALES_MANAGER')" +
            " and hasPermission(#id, 'USER', 'update')")
    public ResponseEntity<ApiResponse<StaffResponse>> updateStaff(@PathVariable Long id, @Validated(UpdateStaffRequest.UpdateGroup.class) @RequestBody UpdateStaffRequest payload, Authentication authentication) throws BadRequestException {
        return ResponseEntity.ok().body(new ApiResponse<>(true, "update staff success", null, userMapper.toStaffDetailDto(userService.updateStaff(id, payload, authentication))));
    }

    @DeleteMapping("/staff/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN', 'RISK_MANAGER', 'OPERATION_MANAGER', 'CREDIT_MANAGER', 'SALES_MANAGER')" +
            " and hasPermission(#id, 'USER', 'delete')")
    public ResponseEntity<ApiResponse<String>> deleteStaff(@PathVariable Long id, Authentication authentication) throws BadRequestException {
        userService.deleteStaff(id, authentication);
        return ResponseEntity.ok().body(new ApiResponse<>(true, "delete staff success", null, null));
    }
}

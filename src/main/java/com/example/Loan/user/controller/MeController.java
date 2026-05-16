package com.example.Loan.user.controller;

import com.example.Loan.user.dto.UserResponse;
import com.example.Loan.user.mapper.UserMapper;
import com.example.Loan.user.model.User;
import com.example.Loan.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MeController {

    private final UserMapper userMapper;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getMe(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(new ApiResponse<>(true, "get me success", null, userMapper.toDto(user)));
    }
}

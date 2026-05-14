package com.example.Loan.authentication.controller;

import com.example.Loan.authentication.dto.AuthenticationRequest;
import com.example.Loan.authentication.dto.AuthenticationResponse;
import com.example.Loan.authentication.dto.RegisterRequest;
import com.example.Loan.authentication.service.AuthService;
import com.example.Loan.core.exception.AppException;
import com.example.Loan.core.exception.UnauthenticateException;
import com.example.Loan.user.dto.ChangePasswordRequest;
import com.example.Loan.user.dto.UserRequest;
import com.example.Loan.user.dto.UserResponse;
import com.example.Loan.user.mapper.UserMapper;
import com.example.Loan.utils.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserMapper userMapper;


    @PostMapping("/public/login")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> login(@RequestBody AuthenticationRequest payload) throws UnauthenticateException {
        return ResponseEntity.ok().body(new ApiResponse<>(true, "login success", null, authService.login(payload)));
    }

    @PostMapping("/public/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest payload) {
        try{
            return ResponseEntity.ok().body(
                    new ApiResponse<>(
                            true,
                            "register success",
                            null, userMapper.toDto(authService.register(payload)))
            );
        } catch (AppException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), String.valueOf(e.getErrorCode().getCode()),  null));
        }
    }

    @PostMapping("/me/change-password")
    public ResponseEntity<ApiResponse<UserResponse>> changePassword(@Valid @RequestBody ChangePasswordRequest payload, Authentication authentication) {
        try{
            return ResponseEntity.ok().body(
                    new ApiResponse<>(
                            true,
                            "change password success",
                            null, authService.changePassword(payload, authentication))
            );
        } catch (AppException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), String.valueOf(e.getErrorCode().getCode()) , null));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getMe(Authentication authentication) {
        try{
            return ResponseEntity.ok().body(
                    new ApiResponse<>(
                            true,
                            "get me success",
                            null, authService.getMe(authentication))
            );
        } catch (AppException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), String.valueOf(e.getErrorCode().getCode()) , null));
        }
    }

    @PostMapping("/me/create-user")
    public ResponseEntity<ApiResponse<UserResponse>> createUser(Authentication authentication, @Valid @RequestBody UserRequest userRequest) {
        try {
            return ResponseEntity.ok().body(
                    new ApiResponse<>(
                            true,
                            "create user success",
                            null, userMapper.toDto(authService.register(userRequest, authentication)))
            );
        } catch (AppException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), String.valueOf(e.getErrorCode().getCode()) , null));
        }
    }
}

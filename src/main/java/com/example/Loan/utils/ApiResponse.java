package com.example.Loan.utils;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class ApiResponse<T> {
    private final boolean success;
    private final String message;
    private final String errorCode;
    private final T data;
    private T errors = null;

    public ApiResponse(boolean success, String message, String errorCode, T data) {

        this.success = success;
        this.message = message;
        this.errorCode = errorCode;
        this.data = data;
    }

    public ApiResponse(boolean success, String message, String errorCode, T data, T errors) {

        this.success = success;
        this.message = message;
        this.errorCode = errorCode;
        this.data = data;
        this.errors = errors;
    }
}

package com.example.Loan.core.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    // Common
    INTERNAL_ERROR(500, 500,"Internal server error"),
    UNAUTHORIZED(401, 401,"Unauthorized"),
    FORBIDDEN(403, 403, "Forbidden"),

    // Auth
    INVALID_TOKEN(1001, 401, "Invalid token"),
    TOKEN_EXPIRED(1002, 401, "Token expired"),
    INVALID_ACCOUNT(1003, 401, "Login failed"),
    UNAUTHENTICATED(1004, 401, "Unauthenticated"),

    // User
    USER_NOT_FOUND(2001, 404, "User not found"),
    USER_ALREADY_EXISTS(2002, 400, "User already exists"),
    USER_INACTIVE(2003, 401, "User inactive"),

    // Validation
    INVALID_INPUT(3001, 400,"Invalid input"),

    // Category
    CATEGORY_NOT_FOUND(4001, 400, "Category not found");

    private final int code;
    private final int httpCode;
    private final String message;
}

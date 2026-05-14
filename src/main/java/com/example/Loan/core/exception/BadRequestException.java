package com.example.Loan.core.exception;

import lombok.Getter;

@Getter
public class BadRequestException extends AppException {
    public BadRequestException(ErrorCode errorCode) {
        super(errorCode);
    }
}

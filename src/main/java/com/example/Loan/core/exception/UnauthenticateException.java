package com.example.Loan.core.exception;

import lombok.Getter;

@Getter
public class UnauthenticateException extends AppException {
    public UnauthenticateException(ErrorCode errorCode) {
        super(errorCode);
    }
}

package com.example.Loan.user.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@SuperBuilder
public class StaffDetailResponse extends StaffResponse {
    private String national;

    private String nationalId;
}

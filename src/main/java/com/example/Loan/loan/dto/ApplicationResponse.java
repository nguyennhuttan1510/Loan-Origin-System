package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class ApplicationResponse {
    private String applicationNumber;
    private Long applicationId;
    private Application.ApplicationChannel channel;
}

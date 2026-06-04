package com.example.Loan.loan.dto;

import lombok.Builder;
import lombok.Data;

@Data
public class UpdateApplicationRequest {

    private UpdateApplicationCustomerInfo customerInfo;

    private UpdateApplicationFinanceInfo financeInfo;

    private UpdateApplicationAssetsInfo assetsInfo;

    private UpdateApplicationCICInfo cicInfo;

    private UpdateApplicationJobInfo jobInfo;

    private UpdateApplicationLoanInfo loanInfo;

    private UpdateApplicationRelationshipInfo relationshipInfo;
}

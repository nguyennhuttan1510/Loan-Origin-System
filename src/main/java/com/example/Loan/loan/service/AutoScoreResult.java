package com.example.Loan.loan.service;


import lombok.Data;

import java.math.BigDecimal;

/*
* AUTO SCORE = (CS × 0.35) + (IS × 0.25) + (ES × 0.20) + (CH × 0.15) + (CC × 0.05)

Where:
- CS = Credit Score (0-100)
- IS = Income Stability Score (0-100)
- ES = Employment Stability Score (0-100)
- CH = Credit History Score (0-100)
- CC = Collateral Coverage Score (0-100)

Final AUTO SCORE = (Sum × 10) → Range: 0-1000
* */

@Data
public class AutoScoreResult {

    /*
    * CS = (CIC_Normalized × 0.5) + (Payment_History × 0.3) +
     (Credit_Util × 0.15) + (Account_Age × 0.05)

CIC_Normalized:
- CIC ≥ 750: 100 points
- CIC 700-749: 85 points
- CIC 650-699: 70 points
- CIC 600-649: 55 points
- CIC 550-599: 40 points
- CIC < 550: 20 points

Payment_History:
- No late payments: 100 points
- 1-2 late payments (< 30 days): 80 points
- 3-5 late payments: 60 points
- 6+ late payments or > 30 days: 30 points
- Default history: 0 points

Credit_Util (Total Debt / Total Credit Limit):
- < 30%: 100 points
- 30-50%: 80 points
- 50-70%: 60 points
- 70-90%: 40 points
- > 90%: 20 points

Account_Age (Years of credit history):
- ≥ 10 years: 100 points
- 7-9 years: 80 points
- 5-6 years: 60 points
- 3-4 years: 40 points
- < 3 years: 20 points
    * */

    private double creditScore;


    /*
    *
    * IS = (Income_Level × 0.4) + (DTI_Score × 0.35) +
     (Income_Source × 0.15) + (Income_Trend × 0.1)

Income_Level (Monthly Income / Requested Loan EMI):
- Ratio ≥ 5x: 100 points
- Ratio 4-5x: 85 points
- Ratio 3-4x: 70 points
- Ratio 2-3x: 50 points
- Ratio < 2x: 20 points

DTI_Score (Monthly Debt Payment / Monthly Income):
- DTI ≤ 20%: 100 points
- DTI 20-30%: 85 points
- DTI 30-40%: 70 points
- DTI 40-50%: 50 points
- DTI > 50%: 20 points

Income_Source:
- Salaried (Government/Large Corp): 100 points
- Salaried (SME): 80 points
- Self-employed (established): 70 points
- Self-employed (new): 50 points
- Freelancer/Contract: 40 points

Income_Trend (Last 6 months):
- Increasing: 100 points
- Stable: 80 points
- Slightly decreasing: 50 points
- Significantly decreasing: 20 points*/

    private double incomeStabilityScore;


    /*
    * ES = (Duration × 0.5) + (Employer_Type × 0.3) +
     (Industry × 0.15) + (Role × 0.05)

Duration (Months at current employer):
- ≥ 36 months: 100 points
- 24-35 months: 85 points
- 12-23 months: 70 points
- 6-11 months: 50 points
- < 6 months: 30 points

Employer_Type:
- Government: 100 points
- Fortune 500/Listed: 90 points
- Established SME (> 10 years): 75 points
- SME (5-10 years): 60 points
- Startup (< 5 years): 40 points
- Self-employed: 50 points

Industry:
- Healthcare/Education/Government: 100 points
- IT/Finance/FMCG: 85 points
- Manufacturing/Retail: 70 points
- Real Estate/Construction: 60 points
- Hospitality/Travel: 50 points

Role:
- Manager/Director: 100 points
- Senior Professional: 85 points
- Mid-level: 70 points
- Junior: 60 points
    * */

    private double employmentStabilityScore;


    /*
    * CH = (Past_Loans × 0.4) + (Active_Loans × 0.3) +
     (Repayment × 0.25) + (Inquiries × 0.05)

Past_Loans (Successfully closed loans):
- ≥ 3 loans: 100 points
- 2 loans: 85 points
- 1 loan: 70 points
- 0 loans: 50 points (new customer)

Active_Loans:
- 0 active: 100 points
- 1 active: 85 points
- 2 active: 70 points
- 3+ active: 50 points

Repayment (On-time payment %):
- 100%: 100 points
- 95-99%: 85 points
- 90-94%: 70 points
- 85-89%: 50 points
- < 85%: 20 points

Inquiries (Last 6 months):
- 0-1: 100 points
- 2-3: 80 points
- 4-5: 60 points
- 6+: 30 points (credit hungry)
    * */

    private double creditHistoryScore;


    /*
    * CC = (LTV_Score × 0.5) + (Type × 0.3) + (Liquidity × 0.2)

LTV_Score (Loan / Collateral Value):
- LTV ≤ 50%: 100 points
- LTV 50-70%: 85 points
- LTV 70-80%: 70 points
- LTV 80-90%: 50 points
- LTV > 90%: 30 points
- No collateral: 0 points

Type:
- Real Estate (urban): 100 points
- Real Estate (rural): 85 points
- Gold: 90 points
- Vehicles: 70 points
- Securities: 80 points
- Fixed Deposit: 100 points
- No collateral: 50 points

Liquidity:
- High (can sell in < 1 month): 100 points
- Medium (1-3 months): 80 points
- Low (> 3 months): 60 points
    * */

    private double collateralCoverageScore;

    private double totalScore;

    private String grade;

    private BigDecimal dti;

    private BigDecimal emi;
}

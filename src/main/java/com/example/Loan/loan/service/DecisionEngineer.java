package com.example.Loan.loan.service;

import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.CustomerLoan;
import org.jspecify.annotations.NonNull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DecisionEngineer {

    public static DecisionResult calculateDecision(Application application) {
        DecisionResult reject = checkAutoReject(application);
        if(reject != null) {
            return reject;
        }

        DecisionResult autoApprove = checkAutoApproval(application);
        if (autoApprove != null ) {
            return autoApprove;
        }

        return checkManualReview(application);
    };

    // ==================== AUTO REJECTION ====================

    /**
     * 7.3 Auto Rejection Rules
     * Returns REJECT if ANY condition is met
     */
    private static DecisionResult checkAutoReject(Application application) {
        List<String> reasons = new ArrayList<>();

        // x Auto score < 500
        if( application.getAutoScoreTotal() < 500) {
            reasons.add(String.format("Auto Score quá thấp: %d < 500", (int) application.getAutoScoreTotal()));
        }

        // ✗ Risk Score > 60
        if (application.getRiskScoreTotal() > 60) {
            reasons.add(String.format("Risk Score quá cao: %d > 60", application.getRiskScoreTotal()));
        }

        // ✗ DTI > 60%
        if (AutoScoreEngineer.calculateDTI(application).compareTo(new BigDecimal("60")) > 0) {
            reasons.add(String.format("DTI vượt ngưỡng: %.2f%% > 60%%", AutoScoreEngineer.calculateDTI(application)));
        }

        // ✗ CIC Score < 600
        if (application.getCicScore() != null && application.getCicScore() < 600) {
            reasons.add(String.format("CIC Score không đủ: %d < 600", application.getCicScore()));
        }

        // ✗ Active defaults
        if (Boolean.TRUE.equals(application.getHasDefaultHistory())) {
            reasons.add("Có lịch sử vỡ nợ");
        }
//
//        // ✗ Bankruptcy history
//        if (Boolean.TRUE.equals(params.getHasBankruptcy())) {
//            reasons.add("Có lịch sử phá sản");
//        }

        // ✗ Employment duration < 3 months
        if (application.getEmploymentDurationMonths() != null && application.getEmploymentDurationMonths() < 3) {
            reasons.add(String.format("Thời gian làm việc quá ngắn: %d tháng < 3 tháng",
                    application.getEmploymentDurationMonths()));
        }

        // ✗ Age + Tenure > 70 years
        int sumAgeTenure = application.getAge() + (application.getRequestedTenureMonths() /12);
        if (sumAgeTenure > 70) {
            reasons.add(String.format("Tuổi khi đáo hạn vượt quy định: %d > 70", sumAgeTenure));
        }

//        // ✗ Fraudulent information detected
//        if (Boolean.TRUE.equals(params.getHasFraud())) {
//            reasons.add("Phát hiện dấu hiệu gian lận");
//        }

        // If ANY rejection reason found → REJECT
        if (!reasons.isEmpty()) {
            return DecisionResult.builder()
                    .decision(Application.DecisionStatus.REJECTED)
                    .reasons(reasons)
                    .message("TỪ CHỐI - Không đáp ứng tiêu chí tối thiểu")
                    .build();
        }

        return null; // No rejection
    };

    // ==================== AUTO APPROVAL ====================

    /**
     * 7.1 Auto Approval Rules
     * Returns APPROVE only if ALL conditions are met
     */
    private static DecisionResult checkAutoApproval(Application application) {
        List<String> failedConditions = new ArrayList<>();

        // ✓ Auto Score >= 750
        if (application.getAutoScoreTotal() < 750) {
            failedConditions.add(String.format("Auto Score chưa đạt: %d < 750",
                    (int) application.getAutoScoreTotal()));
        }

        // ✓ Risk Score <= 30
        if (application.getRiskScoreTotal() >= 36) {
            failedConditions.add(String.format("Risk Score còn cao: %d > 36",
                    (int) application.getRiskScoreTotal()));
        }

        // ✓ DTI <= 40%
        if (AutoScoreEngineer.calculateDTI(application).compareTo(new BigDecimal("40")) > 0) {
            failedConditions.add(String.format("DTI cao: %.2f%% > 40%%",
                    AutoScoreEngineer.calculateDTI(application)));
        }

        // ✓ CIC Score >= 700
        if (application.getCicScore() == null || application.getCicScore() < 700) {
            failedConditions.add(String.format("CIC Score chưa đủ: %d < 700",
                    application.getCicScore()));
        }

        // ✓ No past defaults
        if (Boolean.TRUE.equals(application.getHasDefaultHistory())) {
            failedConditions.add("Có lịch sử vỡ nợ");
        }

        // ✓ Employment duration >= 12 months
        if (application.getEmploymentDurationMonths() == null || application.getEmploymentDurationMonths() < 12) {
            failedConditions.add(String.format("Thời gian làm việc chưa đủ: %d tháng < 12 tháng",
                    application.getEmploymentDurationMonths()));
        }

        // ✓ Requested amount within limits
        if (application.getRequestedAmount() == null ||
                application.getRequestedAmount().compareTo(BigDecimal.ZERO) <= 0) {
            failedConditions.add("Số tiền vay không hợp lệ");
        }

        // ALL conditions must pass for auto approval
        if (failedConditions.isEmpty()) {
            List<String> passedReasons = getPassedReasons();

            return DecisionResult.builder()
                    .decision(Application.DecisionStatus.APPROVED)
                    .reasons(passedReasons)
                    .message("PHÊ DUYỆT TỰ ĐỘNG")
                    .build();
        }

        return null; // Cannot auto-approve
    }

    private static @NonNull List<String> getPassedReasons() {
        List<String> passedReasons = new ArrayList<>();
        passedReasons.add("Đáp ứng tất cả 7 tiêu chí phê duyệt tự động");
        passedReasons.add("✓ Auto Score >= 750");
        passedReasons.add("✓ Risk Score <= 30");
        passedReasons.add("✓ DTI <= 40%");
        passedReasons.add("✓ CIC Score >= 700");
        passedReasons.add("✓ Không có nợ xấu");
        passedReasons.add("✓ Thời gian làm việc >= 12 tháng");
        passedReasons.add("✓ Số tiền vay hợp lệ");
        return passedReasons;
    }

    // ==================== MANUAL REVIEW ====================

    /**
     * 7.2 Manual Review Rules
     * Default decision if not rejected or approved
     */
    private static DecisionResult checkManualReview(Application application) {
        List<String> reasons = new ArrayList<>();

        // ⚠ Auto Score 500-749
        if (application.getAutoScoreTotal() >= 500 && application.getAutoScoreTotal() <= 749) {
            reasons.add(String.format("Auto Score ở mức trung bình: %d (500-749)",
                    (int) application.getAutoScoreTotal()));
        }

        // ⚠ Risk Score 31-60
        if (application.getRiskScoreTotal() >= 36 && application.getRiskScoreTotal() <= 60) {
            reasons.add(String.format("Risk Score cần đánh giá: %d (36-60)",
                    application.getRiskScoreTotal()));
        }

        // ⚠ DTI 40-50%
        if (AutoScoreEngineer.calculateDTI(application).compareTo(new BigDecimal("40")) >= 0 &&
                AutoScoreEngineer.calculateDTI(application).compareTo(new BigDecimal("50")) <= 0) {
            reasons.add(String.format("DTI cần xem xét: %.2f%% (40-50%%)",
                    AutoScoreEngineer.calculateDTI(application)));
        }

        // ⚠ CIC Score 650-699
        if (application.getCicScore() != null &&
                application.getCicScore() >= 650 && application.getCicScore() <= 699) {
            reasons.add(String.format("CIC Score cần xác minh: %d (650-699)",
                    application.getCicScore()));
        }

//        // ⚠ Self-employed
//        if (Boolean.TRUE.equals(params.getIsSelfEmployed())) {
//            reasons.add("Khách hàng tự kinh doanh - cần xác minh thu nhập");
//        }

        // ⚠ Past late payments (< 60 days)
        if (application.getLatePaymentCount() != null && application.getLatePaymentCount() > 0 &&
                application.getMaxDaysLate() != null && application.getMaxDaysLate() < 60) {
            reasons.add(String.format("Có %d lần trả muộn (tối đa %d ngày)",
                    application.getLatePaymentCount(), application.getMaxDaysLate()));
        }

        // ⚠ Employment duration 6-12 months
        if (application.getEmploymentDurationMonths() != null &&
                application.getEmploymentDurationMonths() >= 6 && application.getEmploymentDurationMonths() <= 12) {
            reasons.add(String.format("Thời gian làm việc cần xác nhận: %d tháng (6-12)",
                    application.getEmploymentDurationMonths()));
        }

        // ⚠ High-value loan (> 500M VND)
        if (application.getRequestedAmount() != null &&
                application.getRequestedAmount().compareTo(new BigDecimal("500000000")) > 0) {
            reasons.add(String.format("Khoản vay giá trị cao: %,d VND (> 500M)",
                    application.getRequestedAmount().longValue()));
        }

        // Add default reason if no specific reason found
        if (reasons.isEmpty()) {
            reasons.add("Cần xem xét thủ công để đưa ra quyết định cuối cùng");
        }

        return DecisionResult.builder()
                .decision(Application.DecisionStatus.MANUAL_REVIEW)
                .reasons(reasons)
                .message("XEM XÉT THỦ CÔNG")
                .build();
    }
}

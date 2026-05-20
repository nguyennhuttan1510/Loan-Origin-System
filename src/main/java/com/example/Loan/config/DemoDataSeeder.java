package com.example.Loan.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.util.JSONPObject;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Seeds 10 demo loan applications into Redis on first startup.
 * Subsequent restarts are no-ops (sentinel key guards re-seeding).
 * Keys: "application:{applicationNumber}"  TTL: none (infinite)
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DemoDataSeeder implements ApplicationRunner {

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    private static final String APP_KEY      = "application:";
    private static final String SENTINEL_KEY = "application:seeded";

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if (Boolean.TRUE.equals(redisTemplate.hasKey(SENTINEL_KEY))) {
            log.info("Demo loan applications already seeded — skipping.");
            return;
        }
        for (Map<String, Object> app : buildCases()) {
            String key  = APP_KEY + app.get("applicationNumber");
            String json = objectMapper.writeValueAsString(app);
            redisTemplate.opsForValue().set(key, json);   // no TTL = infinite
        }
        redisTemplate.opsForValue().set(SENTINEL_KEY, "true");
        log.info("Seeded 10 demo loan applications to Redis.");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Cases
    // ─────────────────────────────────────────────────────────────────────────

    private List<Map<String, Object>> buildCases() {
        return List.of(

            // ── AUTO APPROVED (autoScore ≥ 750, riskScore ≤ 35, DTI ≤ 40%, cicScore ≥ 700) ──

            app("APP-2024-000001")
                .borrower("borrower-001", "Nguyen Van An", 32, "MALE", "MARRIED")
                .loan("PL-001", 200_000_000, 24, "Tiêu dùng cá nhân và mua sắm")
                .employment("FULL_TIME", "Viettel Group", "IT", "Senior Software Engineer", 36, "PERMANENT")
                .financials(30_000_000, 0, 9_000_000)
                .credit(750, 7, 3, 1, 0, 0, false, 100.0, 200_000_000, 60_000_000, 30.0, 1)
                .collateral(false, null, 0, false, 0)
                .scores(850, "A", 18, "VERY_LOW")
                .decision("APPROVED", "APPROVED",
                    "PHÊ DUYỆT TỰ ĐỘNG — Đáp ứng đủ 7 tiêu chí: Auto Score 850 ≥ 750; Risk Score 18 ≤ 35; DTI 30% ≤ 40%; CIC 750 ≥ 700; Không nợ xấu; Việc làm 36 tháng ≥ 12 tháng")
                .timestamps("2024-03-01T08:30:00", "2024-03-01T08:31:22")
                .build(),

            app("APP-2024-000002")
                .borrower("borrower-002", "Tran Thi Bich", 38, "FEMALE", "MARRIED")
                .loan("HL-001", 1_500_000_000, 240, "Mua căn hộ chung cư tại TP.HCM")
                .employment("FULL_TIME", "Bộ Giáo dục và Đào tạo", "GOVERNMENT", "Giảng viên Đại học", 48, "PERMANENT")
                .financials(45_000_000, 5_000_000, 12_500_000)
                .credit(720, 9, 2, 1, 1, 8, false, 97.5, 300_000_000, 80_000_000, 26.7, 0)
                .collateral(true, "REAL ESTATE urban - Căn hộ Q7 TP.HCM", 2_000_000_000, false, 0)
                .scores(800, "A", 22, "LOW")
                .decision("APPROVED", "APPROVED",
                    "PHÊ DUYỆT TỰ ĐỘNG — Auto Score 800 ≥ 750; Risk Score 22 ≤ 35; DTI 25% ≤ 40%; CIC 720 ≥ 700; LTV 75%")
                .timestamps("2024-03-05T09:15:00", "2024-03-05T09:16:05")
                .build(),

            app("APP-2024-000003")
                .borrower("borrower-003", "Le Van Cuong", 45, "MALE", "MARRIED")
                .loan("CL-001", 600_000_000, 60, "Mua xe ô tô phục vụ công tác")
                .employment("FULL_TIME", "FPT Software", "IT", "Director of Engineering", 84, "PERMANENT")
                .financials(80_000_000, 10_000_000, 22_000_000)
                .credit(760, 12, 5, 2, 0, 0, false, 100.0, 500_000_000, 100_000_000, 20.0, 0)
                .collateral(true, "VEHICLE - Toyota Camry 2024", 700_000_000, false, 0)
                .scores(880, "A+", 14, "VERY_LOW")
                .decision("APPROVED", "APPROVED",
                    "PHÊ DUYỆT TỰ ĐỘNG — Hồ sơ xuất sắc: Auto Score 880; Risk Score 14; DTI 24.4%")
                .timestamps("2024-03-10T10:00:00", "2024-03-10T10:01:18")
                .build(),

            // ── MANUAL APPROVED (autoScore 500-749, đã qua xem xét thủ công) ──

            app("APP-2024-000004")
                .borrower("borrower-004", "Pham Thi Dung", 35, "FEMALE", "SINGLE")
                .loan("BL-001", 100_000_000, 36, "Bổ sung vốn kinh doanh cửa hàng thời trang")
                .employment("SELF_EMPLOYED", "Cửa hàng Thời trang Dung", "RETAIL", "Chủ cửa hàng", 20, "CONSULTANT")
                .financials(18_000_000, 2_000_000, 7_200_000)
                .credit(680, 3, 1, 1, 1, 10, false, 93.0, 100_000_000, 40_000_000, 40.0, 2)
                .collateral(false, null, 0, true, 1)
                .scores(630, "B", 47, "MEDIUM")
                .decision("APPROVED", "MANUAL_REVIEW",
                    "PHÊ DUYỆT THỦ CÔNG — Xét duyệt sau đánh giá bổ sung: thu nhập kinh doanh ổn định 20 tháng; có người bảo lãnh; 1 lần trả muộn < 10 ngày")
                .timestamps("2024-03-12T14:00:00", "2024-03-15T10:30:00")
                .build(),

            app("APP-2024-000005")
                .borrower("borrower-005", "Hoang Van Em", 27, "MALE", "SINGLE")
                .loan("EL-001", 350_000_000, 96, "Du học Thạc sĩ tại Đại học Melbourne, Úc")
                .employment("PART_TIME", "Trường THPT Nguyễn Huệ", "EDUCATION", "Giáo viên bán thời gian", 10, "FIXED_TERM")
                .financials(10_000_000, 3_000_000, 5_200_000)
                .credit(660, 2, 0, 0, 0, 0, false, 100.0, 0, 0, 0.0, 1)
                .collateral(false, null, 0, true, 2)
                .scores(600, "B", 52, "MEDIUM")
                .decision("APPROVED", "MANUAL_REVIEW",
                    "PHÊ DUYỆT THỦ CÔNG — Mục đích giáo dục hợp lệ; 2 người bảo lãnh đủ điều kiện; thư chấp nhận từ Đại học Melbourne đã xác minh")
                .timestamps("2024-03-18T09:00:00", "2024-03-22T16:00:00")
                .build(),

            app("APP-2024-000006")
                .borrower("borrower-006", "Nguyen Thi Phuong", 40, "FEMALE", "MARRIED")
                .loan("HL-001", 900_000_000, 180, "Mua nhà ở cho gia đình 4 người")
                .employment("FULL_TIME", "Vingroup JSC", "REAL ESTATE", "Senior Project Manager", 14, "PERMANENT")
                .financials(28_000_000, 3_000_000, 12_400_000)
                .credit(670, 4, 1, 1, 1, 15, false, 91.0, 150_000_000, 60_000_000, 40.0, 1)
                .collateral(true, "REAL ESTATE - Nhà phố Bình Dương", 1_300_000_000, false, 0)
                .scores(580, "B", 55, "HIGH")
                .decision("APPROVED", "MANUAL_REVIEW",
                    "PHÊ DUYỆT CÓ ĐIỀU KIỆN — LTV 69.2% trong hạn mức; thu nhập đủ trả EMI; yêu cầu mua bảo hiểm nhân thọ và bổ sung xác nhận thu nhập tháng 14-15")
                .timestamps("2024-03-20T11:00:00", "2024-03-27T14:45:00")
                .build(),

            // ── REJECTED ──

            app("APP-2024-000007")
                .borrower("borrower-007", "Tran Van Giang", 29, "MALE", "SINGLE")
                .loan("PL-001", 50_000_000, 12, "Chi tiêu cá nhân")
                .employment("FREELANCER", "Tự do", "HOSPITALITY", "Thiết kế đồ họa tự do", 2, "CONSULTANT")
                .financials(8_000_000, 500_000, 5_600_000)
                .credit(550, 1, 0, 0, 3, 30, true, 55.0, 0, 0, 0.0, 4)
                .collateral(false, null, 0, false, 0)
                .scores(380, "D", 78, "VERY_HIGH")
                .decision("REJECTED", "REJECTED",
                    "TỪ CHỐI TỰ ĐỘNG — Auto Score 380 < 500; Lịch sử vỡ nợ; Thời gian làm việc 2 tháng < 3 tháng; DTI 65.9% > 60%; CIC 550 < 600; Risk Score 78 > 60")
                .timestamps("2024-02-10T10:00:00", "2024-02-10T10:00:45")
                .build(),

            app("APP-2024-000008")
                .borrower("borrower-008", "Le Thi Huong", 44, "FEMALE", "DIVORCED")
                .loan("BL-001", 200_000_000, 60, "Mở rộng kinh doanh quán ăn")
                .employment("SELF_EMPLOYED", "Quán ăn Hương Quê", "HOSPITALITY", "Chủ quán", 6, "CONSULTANT")
                .financials(12_000_000, 1_000_000, 8_400_000)
                .credit(580, 2, 0, 1, 5, 20, false, 70.0, 80_000_000, 70_000_000, 87.5, 3)
                .collateral(false, null, 0, false, 0)
                .scores(440, "D", 72, "VERY_HIGH")
                .decision("REJECTED", "REJECTED",
                    "TỪ CHỐI TỰ ĐỘNG — Auto Score 440 < 500; CIC Score 580 < 600; DTI 64.6% > 60%; Risk Score 72 > 60; Sử dụng hạn mức tín dụng 87.5% quá cao")
                .timestamps("2024-02-15T13:30:00", "2024-02-15T13:30:52")
                .build(),

            app("APP-2024-000009")
                .borrower("borrower-009", "Pham Van Ich", 55, "MALE", "MARRIED")
                .loan("PDL-001", 20_000_000, 3, "Chi phí y tế khẩn cấp")
                .employment("UNEMPLOYED", "Không", "OTHER", "Thất nghiệp", 0, null)
                .financials(5_000_000, 0, 3_500_000)
                .credit(480, 0, 0, 0, 8, 45, true, 30.0, 0, 0, 0.0, 6)
                .collateral(false, null, 0, false, 0)
                .scores(290, "D", 88, "VERY_HIGH")
                .decision("REJECTED", "REJECTED",
                    "TỪ CHỐI TỰ ĐỘNG — Auto Score 290 < 500; CIC Score 480 < 600; Lịch sử vỡ nợ; Không có việc làm (0 tháng < 3 tháng); DTI 70% > 60%; Risk Score 88 > 60")
                .timestamps("2024-02-20T15:00:00", "2024-02-20T15:01:03")
                .build(),

            // ── MANUAL REVIEW — đang chờ xét duyệt ──

            app("APP-2024-000010")
                .borrower("borrower-010", "Nguyen Van Khanh", 30, "MALE", "SINGLE")
                .loan("PL-001", 150_000_000, 48, "Đầu tư học tập nâng cao kỹ năng và cải thiện cuộc sống")
                .employment("FULL_TIME", "Nam A Bank", "FINANCE", "Credit Analyst", 9, "PERMANENT")
                .financials(15_000_000, 2_000_000, 6_750_000)
                .credit(665, 2, 1, 1, 1, 10, false, 88.0, 80_000_000, 30_000_000, 37.5, 1)
                .collateral(false, null, 0, false, 0)
                .scores(620, "B", 48, "MEDIUM")
                .decision("UNDER_REVIEW", "MANUAL_REVIEW",
                    "ĐANG XEM XÉT THỦ CÔNG — Thời gian làm việc 9 tháng (6-12); DTI 39.7% cần xem xét; CIC 665 (650-699); Đã phân công tín dụng viên")
                .timestamps("2024-04-01T08:00:00", null)
                .build()
        );
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Builder
    // ─────────────────────────────────────────────────────────────────────────

    private AppBuilder app(String applicationNumber) {
        return new AppBuilder(applicationNumber);
    }

    private static class AppBuilder {
        private final Map<String, Object> m = new LinkedHashMap<>();

        AppBuilder(String applicationNumber) {
            m.put("applicationNumber", applicationNumber);
        }

        AppBuilder borrower(String id, String name, int age, String gender, String maritalStatus) {
            m.put("borrowerId", id);
            m.put("borrowerName", name);
            m.put("age", age);
            m.put("gender", gender);
            m.put("maritalStatus", maritalStatus);
            return this;
        }

        AppBuilder loan(String productCode, long amount, int tenureMonths, String purpose) {
            m.put("loanProductCode", productCode);
            m.put("requestedAmount", amount);
            m.put("requestedTenureMonths", tenureMonths);
            m.put("purpose", purpose);
            m.put("channel", "CUSTOMER_SELF");
            return this;
        }

        AppBuilder employment(String type, String employer, String industry,
                              String jobTitle, int durationMonths, String contractType) {
            m.put("employmentType", type);
            m.put("employerName", employer);
            m.put("industry", industry);
            m.put("jobTitle", jobTitle);
            m.put("employmentDurationMonths", durationMonths);
            m.put("contractType", contractType);
            return this;
        }

        /** monthlyIncome, otherIncome, monthlyDebtPayments */
        AppBuilder financials(long monthlyIncome, long otherIncome, long monthlyDebtPayments) {
            m.put("monthlyIncome", monthlyIncome);
            m.put("otherIncome", otherIncome);
            m.put("totalMonthlyIncome", monthlyIncome + otherIncome);
            m.put("monthlyDebtPayments", monthlyDebtPayments);
            double dti = (monthlyIncome + otherIncome) > 0
                ? Math.round((double) monthlyDebtPayments / (monthlyIncome + otherIncome) * 10000.0) / 100.0
                : 0.0;
            m.put("dtiRatio", dti);
            return this;
        }

        /** CIC / credit bureau data */
        AppBuilder credit(int cicScore, int creditHistoryYears,
                          int closedLoans, int activeLoans,
                          int latePaymentCount, int maxDaysLate,
                          boolean hasDefaultHistory, double onTimePaymentPct,
                          long totalCreditLimit, long totalDebtOutstanding,
                          double creditUtilizationRatio, int inquiriesLast6Months) {
            m.put("cicScore", cicScore);
            m.put("creditHistoryYears", creditHistoryYears);
            m.put("closedLoansCount", closedLoans);
            m.put("activeLoansCount", activeLoans);
            m.put("latePaymentCount", latePaymentCount);
            m.put("maxDaysLate", maxDaysLate);
            m.put("hasDefaultHistory", hasDefaultHistory);
            m.put("onTimePaymentPercentage", onTimePaymentPct);
            m.put("totalCreditLimit", totalCreditLimit);
            m.put("totalDebtOutstanding", totalDebtOutstanding);
            m.put("creditUtilizationRatio", creditUtilizationRatio);
            m.put("inquiriesLast6Months", inquiriesLast6Months);
            return this;
        }

        AppBuilder collateral(boolean hasCollateral, String description,
                              long estimatedValue, boolean hasGuarantor, int numberOfGuarantors) {
            m.put("hasCollateral", hasCollateral);
            m.put("collateralDescription", description);
            m.put("estimatedCollateralValue", estimatedValue);
            m.put("hasGuarantor", hasGuarantor);
            m.put("numberOfGuarantors", numberOfGuarantors);
            return this;
        }

        AppBuilder scores(int autoScoreTotal, String autoScoreGrade,
                          int riskScoreTotal, String riskRating) {
            m.put("autoScoreTotal", autoScoreTotal);
            m.put("autoScoreGrade", autoScoreGrade);
            m.put("riskScoreTotal", riskScoreTotal);
            m.put("riskRating", riskRating);
            return this;
        }

        AppBuilder decision(String status, String underwritingDecision, String decisionReason) {
            m.put("status", status);
            m.put("underwritingDecision", underwritingDecision);
            m.put("decisionReason", decisionReason);
            return this;
        }

        AppBuilder timestamps(String submittedAt, String reviewedAt) {
            m.put("submittedAt", submittedAt);
            m.put("reviewedAt", reviewedAt);
            return this;
        }

        Map<String, Object> build() {
            return m;
        }
    }
}

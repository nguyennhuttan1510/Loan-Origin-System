package com.example.Loan.seeder.service;

import com.example.Loan.seeder.model.LoanApplicationSeed;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@AllArgsConstructor
@Slf4j
public class LoanApplicationSeederServiceImpl implements SeederService{

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    private static final String APP_KEY      = "application:";
    private static final String SENTINEL_KEY = "application:seeded";

    private static double dti(long income, long other, long debt) {
        long total = income + other;
        return total > 0 ? Math.round((double) debt / total * 10000.0) / 100.0 : 0.0;
    }


    public List<LoanApplicationSeed> buildCases() {
        return List.of(

                // ── AUTO APPROVED ─────────────────────────────────────────────────
                // autoScore ≥ 750, riskScore ≤ 35, DTI ≤ 40%, cicScore ≥ 700

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000001")
                        .borrowerId("borrower-001").borrowerName("Nguyen Van An").age(32).gender("MALE").maritalStatus("MARRIED")
                        .loanProductCode("PL-001").requestedAmount(200_000_000).requestedTenureMonths(24)
                        .purpose("Tiêu dùng cá nhân và mua sắm").channel("CUSTOMER_SELF")
                        .employmentType("FULL_TIME").employerName("Viettel Group").industry("IT")
                        .jobTitle("Senior Software Engineer").employmentDurationMonths(36).contractType("PERMANENT")
                        .monthlyIncome(30_000_000).otherIncome(0).totalMonthlyIncome(30_000_000)
                        .monthlyDebtPayments(9_000_000).dtiRatio(dti(30_000_000, 0, 9_000_000))
                        .cicScore(750).creditHistoryYears(7).closedLoansCount(3).activeLoansCount(1)
                        .latePaymentCount(0).maxDaysLate(0).hasDefaultHistory(false).onTimePaymentPercentage(100.0)
                        .totalCreditLimit(200_000_000).totalDebtOutstanding(60_000_000).creditUtilizationRatio(30.0).inquiriesLast6Months(1)
                        .hasCollateral(false).hasGuarantor(false).numberOfGuarantors(0)
                        .autoScoreTotal(850).autoScoreGrade("A").riskScoreTotal(18).riskRating("VERY_LOW")
                        .status("APPROVED").underwritingDecision("APPROVED")
                        .decisionReason("PHÊ DUYỆT TỰ ĐỘNG — Auto Score 850 ≥ 750; Risk Score 18 ≤ 35; DTI 30% ≤ 40%; CIC 750 ≥ 700; Việc làm 36 tháng ≥ 12 tháng")
                        .submittedAt("2024-03-01T08:30:00").reviewedAt("2024-03-01T08:31:22")
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000002")
                        .borrowerId("borrower-002").borrowerName("Tran Thi Bich").age(38).gender("FEMALE").maritalStatus("MARRIED")
                        .loanProductCode("HL-001").requestedAmount(1_500_000_000).requestedTenureMonths(240)
                        .purpose("Mua căn hộ chung cư tại TP.HCM").channel("CUSTOMER_SELF")
                        .employmentType("FULL_TIME").employerName("Bộ Giáo dục và Đào tạo").industry("GOVERNMENT")
                        .jobTitle("Giảng viên Đại học").employmentDurationMonths(48).contractType("PERMANENT")
                        .monthlyIncome(45_000_000).otherIncome(5_000_000).totalMonthlyIncome(50_000_000)
                        .monthlyDebtPayments(12_500_000).dtiRatio(dti(45_000_000, 5_000_000, 12_500_000))
                        .cicScore(720).creditHistoryYears(9).closedLoansCount(2).activeLoansCount(1)
                        .latePaymentCount(1).maxDaysLate(8).hasDefaultHistory(false).onTimePaymentPercentage(97.5)
                        .totalCreditLimit(300_000_000).totalDebtOutstanding(80_000_000).creditUtilizationRatio(26.7).inquiriesLast6Months(0)
                        .hasCollateral(true).collateralDescription("REAL ESTATE urban - Căn hộ Q7 TP.HCM")
                        .estimatedCollateralValue(2_000_000_000).hasGuarantor(false).numberOfGuarantors(0)
                        .autoScoreTotal(800).autoScoreGrade("A").riskScoreTotal(22).riskRating("LOW")
                        .status("APPROVED").underwritingDecision("APPROVED")
                        .decisionReason("PHÊ DUYỆT TỰ ĐỘNG — Auto Score 800 ≥ 750; Risk Score 22 ≤ 35; DTI 25% ≤ 40%; CIC 720 ≥ 700; LTV 75%")
                        .submittedAt("2024-03-05T09:15:00").reviewedAt("2024-03-05T09:16:05")
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000003")
                        .borrowerId("borrower-003").borrowerName("Le Van Cuong").age(45).gender("MALE").maritalStatus("MARRIED")
                        .loanProductCode("CL-001").requestedAmount(600_000_000).requestedTenureMonths(60)
                        .purpose("Mua xe ô tô phục vụ công tác").channel("CUSTOMER_SELF")
                        .employmentType("FULL_TIME").employerName("FPT Software").industry("IT")
                        .jobTitle("Director of Engineering").employmentDurationMonths(84).contractType("PERMANENT")
                        .monthlyIncome(80_000_000).otherIncome(10_000_000).totalMonthlyIncome(90_000_000)
                        .monthlyDebtPayments(22_000_000).dtiRatio(dti(80_000_000, 10_000_000, 22_000_000))
                        .cicScore(760).creditHistoryYears(12).closedLoansCount(5).activeLoansCount(2)
                        .latePaymentCount(0).maxDaysLate(0).hasDefaultHistory(false).onTimePaymentPercentage(100.0)
                        .totalCreditLimit(500_000_000).totalDebtOutstanding(100_000_000).creditUtilizationRatio(20.0).inquiriesLast6Months(0)
                        .hasCollateral(true).collateralDescription("VEHICLE - Toyota Camry 2024")
                        .estimatedCollateralValue(700_000_000).hasGuarantor(false).numberOfGuarantors(0)
                        .autoScoreTotal(880).autoScoreGrade("A+").riskScoreTotal(14).riskRating("VERY_LOW")
                        .status("APPROVED").underwritingDecision("APPROVED")
                        .decisionReason("PHÊ DUYỆT TỰ ĐỘNG — Hồ sơ xuất sắc: Auto Score 880; Risk Score 14; DTI 24.4%")
                        .submittedAt("2024-03-10T10:00:00").reviewedAt("2024-03-10T10:01:18")
                        .build(),

                // ── MANUAL APPROVED ───────────────────────────────────────────────
                // autoScore 500-749, đã qua xem xét thủ công

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000004")
                        .borrowerId("borrower-004").borrowerName("Pham Thi Dung").age(35).gender("FEMALE").maritalStatus("SINGLE")
                        .loanProductCode("BL-001").requestedAmount(100_000_000).requestedTenureMonths(36)
                        .purpose("Bổ sung vốn kinh doanh cửa hàng thời trang").channel("CUSTOMER_SELF")
                        .employmentType("SELF_EMPLOYED").employerName("Cửa hàng Thời trang Dung").industry("RETAIL")
                        .jobTitle("Chủ cửa hàng").employmentDurationMonths(20).contractType("CONSULTANT")
                        .monthlyIncome(18_000_000).otherIncome(2_000_000).totalMonthlyIncome(20_000_000)
                        .monthlyDebtPayments(7_200_000).dtiRatio(dti(18_000_000, 2_000_000, 7_200_000))
                        .cicScore(680).creditHistoryYears(3).closedLoansCount(1).activeLoansCount(1)
                        .latePaymentCount(1).maxDaysLate(10).hasDefaultHistory(false).onTimePaymentPercentage(93.0)
                        .totalCreditLimit(100_000_000).totalDebtOutstanding(40_000_000).creditUtilizationRatio(40.0).inquiriesLast6Months(2)
                        .hasCollateral(false).hasGuarantor(true).numberOfGuarantors(1)
                        .autoScoreTotal(630).autoScoreGrade("B").riskScoreTotal(47).riskRating("MEDIUM")
                        .status("APPROVED").underwritingDecision("MANUAL_REVIEW")
                        .decisionReason("PHÊ DUYỆT THỦ CÔNG — Thu nhập kinh doanh ổn định 20 tháng; có người bảo lãnh; 1 lần trả muộn < 10 ngày")
                        .submittedAt("2024-03-12T14:00:00").reviewedAt("2024-03-15T10:30:00")
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000005")
                        .borrowerId("borrower-005").borrowerName("Hoang Van Em").age(27).gender("MALE").maritalStatus("SINGLE")
                        .loanProductCode("EL-001").requestedAmount(350_000_000).requestedTenureMonths(96)
                        .purpose("Du học Thạc sĩ tại Đại học Melbourne, Úc").channel("CUSTOMER_SELF")
                        .employmentType("PART_TIME").employerName("Trường THPT Nguyễn Huệ").industry("EDUCATION")
                        .jobTitle("Giáo viên bán thời gian").employmentDurationMonths(10).contractType("FIXED_TERM")
                        .monthlyIncome(10_000_000).otherIncome(3_000_000).totalMonthlyIncome(13_000_000)
                        .monthlyDebtPayments(5_200_000).dtiRatio(dti(10_000_000, 3_000_000, 5_200_000))
                        .cicScore(660).creditHistoryYears(2).closedLoansCount(0).activeLoansCount(0)
                        .latePaymentCount(0).maxDaysLate(0).hasDefaultHistory(false).onTimePaymentPercentage(100.0)
                        .totalCreditLimit(0).totalDebtOutstanding(0).creditUtilizationRatio(0.0).inquiriesLast6Months(1)
                        .hasCollateral(false).hasGuarantor(true).numberOfGuarantors(2)
                        .autoScoreTotal(600).autoScoreGrade("B").riskScoreTotal(52).riskRating("MEDIUM")
                        .status("APPROVED").underwritingDecision("MANUAL_REVIEW")
                        .decisionReason("PHÊ DUYỆT THỦ CÔNG — Mục đích giáo dục hợp lệ; 2 người bảo lãnh đủ điều kiện; thư nhập học Đại học Melbourne đã xác minh")
                        .submittedAt("2024-03-18T09:00:00").reviewedAt("2024-03-22T16:00:00")
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000006")
                        .borrowerId("borrower-006").borrowerName("Nguyen Thi Phuong").age(40).gender("FEMALE").maritalStatus("MARRIED")
                        .loanProductCode("HL-001").requestedAmount(900_000_000).requestedTenureMonths(180)
                        .purpose("Mua nhà ở cho gia đình 4 người").channel("CUSTOMER_SELF")
                        .employmentType("FULL_TIME").employerName("Vingroup JSC").industry("REAL ESTATE")
                        .jobTitle("Senior Project Manager").employmentDurationMonths(14).contractType("PERMANENT")
                        .monthlyIncome(28_000_000).otherIncome(3_000_000).totalMonthlyIncome(31_000_000)
                        .monthlyDebtPayments(12_400_000).dtiRatio(dti(28_000_000, 3_000_000, 12_400_000))
                        .cicScore(670).creditHistoryYears(4).closedLoansCount(1).activeLoansCount(1)
                        .latePaymentCount(1).maxDaysLate(15).hasDefaultHistory(false).onTimePaymentPercentage(91.0)
                        .totalCreditLimit(150_000_000).totalDebtOutstanding(60_000_000).creditUtilizationRatio(40.0).inquiriesLast6Months(1)
                        .hasCollateral(true).collateralDescription("REAL ESTATE - Nhà phố Bình Dương")
                        .estimatedCollateralValue(1_300_000_000).hasGuarantor(false).numberOfGuarantors(0)
                        .autoScoreTotal(580).autoScoreGrade("B").riskScoreTotal(55).riskRating("HIGH")
                        .status("APPROVED").underwritingDecision("MANUAL_REVIEW")
                        .decisionReason("PHÊ DUYỆT CÓ ĐIỀU KIỆN — LTV 69.2%; thu nhập đủ trả EMI; yêu cầu bảo hiểm nhân thọ và xác nhận thu nhập bổ sung")
                        .submittedAt("2024-03-20T11:00:00").reviewedAt("2024-03-27T14:45:00")
                        .build(),

                // ── REJECTED ──────────────────────────────────────────────────────

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000007")
                        .borrowerId("borrower-007").borrowerName("Tran Van Giang").age(29).gender("MALE").maritalStatus("SINGLE")
                        .loanProductCode("PL-001").requestedAmount(50_000_000).requestedTenureMonths(12)
                        .purpose("Chi tiêu cá nhân").channel("CUSTOMER_SELF")
                        .employmentType("FREELANCER").employerName("Tự do").industry("HOSPITALITY")
                        .jobTitle("Thiết kế đồ họa tự do").employmentDurationMonths(2).contractType("CONSULTANT")
                        .monthlyIncome(8_000_000).otherIncome(500_000).totalMonthlyIncome(8_500_000)
                        .monthlyDebtPayments(5_600_000).dtiRatio(dti(8_000_000, 500_000, 5_600_000))
                        .cicScore(550).creditHistoryYears(1).closedLoansCount(0).activeLoansCount(0)
                        .latePaymentCount(3).maxDaysLate(30).hasDefaultHistory(true).onTimePaymentPercentage(55.0)
                        .totalCreditLimit(0).totalDebtOutstanding(0).creditUtilizationRatio(0.0).inquiriesLast6Months(4)
                        .hasCollateral(false).hasGuarantor(false).numberOfGuarantors(0)
                        .autoScoreTotal(380).autoScoreGrade("D").riskScoreTotal(78).riskRating("VERY_HIGH")
                        .status("REJECTED").underwritingDecision("REJECTED")
                        .decisionReason("TỪ CHỐI TỰ ĐỘNG — Auto Score 380 < 500; Lịch sử vỡ nợ; Việc làm 2 tháng < 3 tháng; DTI 65.9% > 60%; CIC 550 < 600; Risk Score 78 > 60")
                        .submittedAt("2024-02-10T10:00:00").reviewedAt("2024-02-10T10:00:45")
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000008")
                        .borrowerId("borrower-008").borrowerName("Le Thi Huong").age(44).gender("FEMALE").maritalStatus("DIVORCED")
                        .loanProductCode("BL-001").requestedAmount(200_000_000).requestedTenureMonths(60)
                        .purpose("Mở rộng kinh doanh quán ăn").channel("CUSTOMER_SELF")
                        .employmentType("SELF_EMPLOYED").employerName("Quán ăn Hương Quê").industry("HOSPITALITY")
                        .jobTitle("Chủ quán").employmentDurationMonths(6).contractType("CONSULTANT")
                        .monthlyIncome(12_000_000).otherIncome(1_000_000).totalMonthlyIncome(13_000_000)
                        .monthlyDebtPayments(8_400_000).dtiRatio(dti(12_000_000, 1_000_000, 8_400_000))
                        .cicScore(580).creditHistoryYears(2).closedLoansCount(0).activeLoansCount(1)
                        .latePaymentCount(5).maxDaysLate(20).hasDefaultHistory(false).onTimePaymentPercentage(70.0)
                        .totalCreditLimit(80_000_000).totalDebtOutstanding(70_000_000).creditUtilizationRatio(87.5).inquiriesLast6Months(3)
                        .hasCollateral(false).hasGuarantor(false).numberOfGuarantors(0)
                        .autoScoreTotal(440).autoScoreGrade("D").riskScoreTotal(72).riskRating("VERY_HIGH")
                        .status("REJECTED").underwritingDecision("REJECTED")
                        .decisionReason("TỪ CHỐI TỰ ĐỘNG — Auto Score 440 < 500; CIC 580 < 600; DTI 64.6% > 60%; Risk Score 72 > 60; Hạn mức tín dụng 87.5%")
                        .submittedAt("2024-02-15T13:30:00").reviewedAt("2024-02-15T13:30:52")
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000009")
                        .borrowerId("borrower-009").borrowerName("Pham Van Ich").age(55).gender("MALE").maritalStatus("MARRIED")
                        .loanProductCode("PDL-001").requestedAmount(20_000_000).requestedTenureMonths(3)
                        .purpose("Chi phí y tế khẩn cấp").channel("CUSTOMER_SELF")
                        .employmentType("UNEMPLOYED").employerName("Không").industry("OTHER")
                        .jobTitle("Thất nghiệp").employmentDurationMonths(0)
                        .monthlyIncome(5_000_000).otherIncome(0).totalMonthlyIncome(5_000_000)
                        .monthlyDebtPayments(3_500_000).dtiRatio(dti(5_000_000, 0, 3_500_000))
                        .cicScore(480).creditHistoryYears(0).closedLoansCount(0).activeLoansCount(0)
                        .latePaymentCount(8).maxDaysLate(45).hasDefaultHistory(true).onTimePaymentPercentage(30.0)
                        .totalCreditLimit(0).totalDebtOutstanding(0).creditUtilizationRatio(0.0).inquiriesLast6Months(6)
                        .hasCollateral(false).hasGuarantor(false).numberOfGuarantors(0)
                        .autoScoreTotal(290).autoScoreGrade("D").riskScoreTotal(88).riskRating("VERY_HIGH")
                        .status("REJECTED").underwritingDecision("REJECTED")
                        .decisionReason("TỪ CHỐI TỰ ĐỘNG — Auto Score 290 < 500; CIC 480 < 600; Lịch sử vỡ nợ; Thất nghiệp 0 tháng < 3 tháng; DTI 70% > 60%; Risk Score 88 > 60")
                        .submittedAt("2024-02-20T15:00:00").reviewedAt("2024-02-20T15:01:03")
                        .build(),

                // ── MANUAL REVIEW — đang chờ xét duyệt ──────────────────────────

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000010")
                        .borrowerId("borrower-010").borrowerName("Nguyen Van Khanh").age(30).gender("MALE").maritalStatus("SINGLE")
                        .loanProductCode("PL-001").requestedAmount(150_000_000).requestedTenureMonths(48)
                        .purpose("Đầu tư học tập và nâng cao kỹ năng").channel("CUSTOMER_SELF")
                        .employmentType("FULL_TIME").employerName("Nam A Bank").industry("FINANCE")
                        .jobTitle("Credit Analyst").employmentDurationMonths(9).contractType("PERMANENT")
                        .monthlyIncome(15_000_000).otherIncome(2_000_000).totalMonthlyIncome(17_000_000)
                        .monthlyDebtPayments(6_750_000).dtiRatio(dti(15_000_000, 2_000_000, 6_750_000))
                        .cicScore(665).creditHistoryYears(2).closedLoansCount(1).activeLoansCount(1)
                        .latePaymentCount(1).maxDaysLate(10).hasDefaultHistory(false).onTimePaymentPercentage(88.0)
                        .totalCreditLimit(80_000_000).totalDebtOutstanding(30_000_000).creditUtilizationRatio(37.5).inquiriesLast6Months(1)
                        .hasCollateral(false).hasGuarantor(false).numberOfGuarantors(0)
                        .autoScoreTotal(620).autoScoreGrade("B").riskScoreTotal(48).riskRating("MEDIUM")
                        .status("UNDER_REVIEW").underwritingDecision("MANUAL_REVIEW")
                        .decisionReason("ĐANG XEM XÉT THỦ CÔNG — Việc làm 9 tháng (6-12); DTI 39.7%; CIC 665 (650-699); Đã phân công tín dụng viên")
                        .submittedAt("2024-04-01T08:00:00")
                        .build()
        );
    }

    public void applyToStore() {
        if (Boolean.TRUE.equals(redisTemplate.hasKey(SENTINEL_KEY))) {
            log.info("Demo loan applications already seeded — skipping.");
            return;
        }
        List<LoanApplicationSeed> cases = buildCases();
        for (LoanApplicationSeed app : cases) {
            try {
                redisTemplate.opsForValue().set(
                        APP_KEY + app.getApplicationNumber(),
                        objectMapper.writeValueAsString(app)
                );
            } catch (JsonProcessingException e) {
                log.error("Failed to serialize seed case {}: {}", app.getApplicationNumber(), e.getMessage());
            }
        }
        redisTemplate.opsForValue().set(SENTINEL_KEY, "true");
        log.info("Seeded {} demo loan applications to Redis.", cases.size());
    }

    public Set<String> getValue(String key) {
//        return redisTemplate.opsForValue().get(key);
        return redisTemplate.keys("application:A");
    }

    public List<LoanApplicationSeed> getSeeder() {
        Set<String> keys = getKeys(APP_KEY + "APP*");
        List<LoanApplicationSeed> result = new java.util.ArrayList<>();
        for (String key : keys) {
            String json = redisTemplate.opsForValue().get(key);
            if (json == null) continue;
            try {
                result.add(objectMapper.readValue(json, LoanApplicationSeed.class));
            } catch (JsonProcessingException e) {
                log.error("Failed to deserialize key {}: {}", key, e.getMessage());
            }
        }
        return result;
    }

    public Set<String> getKeys(String pattern) {
        return redisTemplate.keys(pattern);
    }
}

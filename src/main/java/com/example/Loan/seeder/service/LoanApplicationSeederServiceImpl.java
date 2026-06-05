package com.example.Loan.seeder.service;

import com.example.Loan.loan.model.Application;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.seeder.model.LoanApplicationSeed;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.json.JsonParseException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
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

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000001")
                        .borrowerId("borrower-001").borrowerName("Nguyen Van An").age(32).dateOfBirth(LocalDate.now().minusYears(32).toString()).gender(Application.Gender.MALE.name()).maritalStatus(Application.MaritalStatus.MARRIED.name())
                        .loanProductCode("PL-001").requestedAmount(200_000_000).requestedTenureMonths(24)
                        .purpose("Tiêu dùng cá nhân và mua sắm").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.FULL_TIME.name()).employerName("Viettel Group").industry("IT")
                        .jobTitle("Senior Software Engineer").employmentDurationMonths(36).contractType(Application.ContractType.PERMANENT.name())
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
                        // form fields
                        .nationalId("001092003456").nationalIdIssueDate("2012-03-20")
                        .nationalIdIssuePlace("Hà Nội").email("nguyenvanan@gmail.com").phone("0987654321")
                        .hasRelationship(Application.HasRelationship.NEW.name())
                        .employerAddress("Tòa nhà Viettel, 285 Cách mạng tháng 8, Hà Nội").employerPhone("02437888888")
                        .businessIncome("0").rentalIncome("0").incomeSource("").livingExpenses("8000000")
                        .realEstateAssets("0").movableAssets("50000000").depositAssets("100000000")
                        .referenceName1("Nguyen Thi Lan").referencePhone1("0912345678").referenceRelation1("spouse")
                        .referenceAddress1("15 Trần Phú, Hà Đông, Hà Nội").existingCustomer("no")
                        .permanentAddress("15 Trần Phú, Hà Đông, Hà Nội").addressLine1("15 Trần Phú, Hà Đông, Hà Nội")
                        .city("Hà Đông").state("Hà Nội").postalCode("100000").country("vn")
                        .residenceType(Application.ResidenceType.OWNED.name()).yearsAtAddress("5")
                        .loanType("consumer").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Lương hàng tháng")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.AUTO.name())
                        .collateralType(Application.CollateralType.NONE.name()).collateralValue("0").insurancePackage(Application.InsurancePackage.A.name()).insurancePaymentMethod(Application.InsurancePaymentMethod.ANNUAL.name())
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000002")
                        .borrowerId("borrower-002").borrowerName("Tran Thi Bich").age(38).dateOfBirth(LocalDate.now().minusYears(38).toString()).gender(Application.Gender.FEMALE.name()).maritalStatus(Application.MaritalStatus.MARRIED.name())
                        .loanProductCode("HL-001").requestedAmount(1_500_000_000).requestedTenureMonths(240)
                        .purpose("Mua căn hộ chung cư tại TP.HCM").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.FULL_TIME.name()).employerName("Bộ Giáo dục và Đào tạo").industry("GOVERNMENT")
                        .jobTitle("Giảng viên Đại học").employmentDurationMonths(48).contractType(Application.ContractType.PERMANENT.name())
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
                        // form fields
                        .nationalId("001086007890").nationalIdIssueDate("2014-08-01")
                        .nationalIdIssuePlace("TP. Hồ Chí Minh").email("tranthibibich@gmail.com").phone("0908765432")
                        .hasRelationship(Application.HasRelationship.EXISTING.name())
                        .employerAddress("89 Đinh Tiên Hoàng, Q1, TP.HCM").employerPhone("02838225678")
                        .businessIncome("0").rentalIncome("5000000").incomeSource("rental").livingExpenses("12000000")
                        .realEstateAssets("2000000000").movableAssets("0").depositAssets("200000000")
                        .referenceName1("Tran Van Nam").referencePhone1("0937654321").referenceRelation1("spouse")
                        .referenceAddress1("12 Nguyễn Văn Linh, Q7, TP.HCM").existingCustomer("yes").accountNumber("1234567890123")
                        .permanentAddress("12 Nguyễn Văn Linh, Q7, TP.HCM").addressLine1("12 Nguyễn Văn Linh, Q7, TP.HCM")
                        .city("Quận 7").state("TP. Hồ Chí Minh").postalCode("700000").country("vn")
                        .residenceType(Application.ResidenceType.OWNED.name()).yearsAtAddress("4")
                        .loanType("home").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Lương + thu nhập cho thuê")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.AUTO.name())
                        .collateralType(Application.CollateralType.REAL_ESTATE.name()).collateralValue("2000000000")
                        .collateralAddress("12 Nguyễn Văn Linh, Q7, TP.HCM").collateralOwnerType(Application.CollateralOwnerType.BORROWER.name())
                        .insurancePackage(Application.InsurancePackage.B.name()).insurancePaymentMethod(Application.InsurancePaymentMethod.ANNUAL.name())
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000003")
                        .borrowerId("borrower-003").borrowerName("Le Van Cuong").age(45).dateOfBirth(LocalDate.now().minusYears(45).toString()).gender(Application.Gender.MALE.name()).maritalStatus(Application.MaritalStatus.MARRIED.name())
                        .loanProductCode("CL-001").requestedAmount(600_000_000).requestedTenureMonths(60)
                        .purpose("Mua xe ô tô phục vụ công tác").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.FULL_TIME.name()).employerName("FPT Software").industry("IT")
                        .jobTitle("Director of Engineering").employmentDurationMonths(84).contractType(Application.ContractType.PERMANENT.name())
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
                        // form fields
                        .nationalId("001079011234").nationalIdIssueDate("2010-12-05")
                        .nationalIdIssuePlace("Hà Nội").email("levancuong@fpt.com").phone("0965432109")
                        .hasRelationship(Application.HasRelationship.EXISTING.name())
                        .employerAddress("FPT Cầu Giấy, 17 Duy Tân, Hà Nội").employerPhone("02437687000")
                        .businessIncome("0").rentalIncome("0").incomeSource("investment").livingExpenses("20000000")
                        .realEstateAssets("500000000").movableAssets("700000000").depositAssets("300000000")
                        .referenceName1("Le Thi Mai").referencePhone1("0985432109").referenceRelation1("spouse")
                        .referenceAddress1("25 Hoàng Diệu, Ba Đình, Hà Nội").existingCustomer("yes").accountNumber("9876543210123")
                        .permanentAddress("25 Hoàng Diệu, Ba Đình, Hà Nội").addressLine1("25 Hoàng Diệu, Ba Đình, Hà Nội")
                        .city("Ba Đình").state("Hà Nội").postalCode("100000").country("vn")
                        .residenceType(Application.ResidenceType.OWNED.name()).yearsAtAddress("10")
                        .loanType("auto").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Lương hàng tháng")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.AUTO.name())
                        .collateralType(Application.CollateralType.VEHICLE.name()).collateralValue("700000000")
                        .collateralAddress("25 Hoàng Diệu, Ba Đình, Hà Nội").collateralOwnerType(Application.CollateralOwnerType.BORROWER.name())
                        .insurancePackage(Application.InsurancePackage.A.name()).insurancePaymentMethod(Application.InsurancePaymentMethod.LUMP_SUM.name())
                        .build(),

                // ── MANUAL APPROVED ───────────────────────────────────────────────

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000004")
                        .borrowerId("borrower-004").borrowerName("Pham Thi Dung").age(35).dateOfBirth(LocalDate.now().minusYears(35).toString()).gender(Application.Gender.FEMALE.name()).maritalStatus(Application.MaritalStatus.SINGLE.name())
                        .loanProductCode("BL-001").requestedAmount(100_000_000).requestedTenureMonths(36)
                        .purpose("Bổ sung vốn kinh doanh cửa hàng thời trang").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.SELF_EMPLOYED.name()).employerName("Cửa hàng Thời trang Dung").industry("RETAIL")
                        .jobTitle("Chủ cửa hàng").employmentDurationMonths(20).contractType(Application.ContractType.CONSULTANT.name())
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
                        // form fields
                        .nationalId("001089004321").nationalIdIssueDate("2016-05-10")
                        .nationalIdIssuePlace("Hà Nội").email("phamthidung@gmail.com").phone("0978901234")
                        .hasRelationship(Application.HasRelationship.NEW.name())
                        .employerAddress("45 Chùa Bộc, Đống Đa, Hà Nội").employerPhone("")
                        .businessIncome("18000000").rentalIncome("0").incomeSource("").livingExpenses("6000000")
                        .realEstateAssets("0").movableAssets("30000000").depositAssets("20000000")
                        .referenceName1("Pham Van Duc").referencePhone1("0912344321").referenceRelation1("parent")
                        .referenceAddress1("45 Chùa Bộc, Đống Đa, Hà Nội").existingCustomer("no")
                        .permanentAddress("45 Chùa Bộc, Đống Đa, Hà Nội").addressLine1("45 Chùa Bộc, Đống Đa, Hà Nội")
                        .city("Đống Đa").state("Hà Nội").postalCode("100000").country("vn")
                        .residenceType(Application.ResidenceType.LIVING_WITH_FAMILY.name()).yearsAtAddress("3")
                        .loanType("consumer").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Thu nhập kinh doanh")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.TRANSFER.name())
                        .collateralType(Application.CollateralType.NONE.name()).collateralValue("0").insurancePackage(Application.InsurancePackage.NONE.name())
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000005")
                        .borrowerId("borrower-005").borrowerName("Hoang Van Em").age(27).dateOfBirth(LocalDate.now().minusYears(27).toString()).gender(Application.Gender.MALE.name()).maritalStatus(Application.MaritalStatus.SINGLE.name())
                        .loanProductCode("EL-001").requestedAmount(350_000_000).requestedTenureMonths(96)
                        .purpose("Du học Thạc sĩ tại Đại học Melbourne, Úc").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.PART_TIME.name()).employerName("Trường THPT Nguyễn Huệ").industry("EDUCATION")
                        .jobTitle("Giáo viên bán thời gian").employmentDurationMonths(10).contractType(Application.ContractType.FIXED_TERM.name())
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
                        // form fields
                        .nationalId("001097009567").nationalIdIssueDate("2020-09-10")
                        .nationalIdIssuePlace("Đà Nẵng").email("hoangvanem@gmail.com").phone("0356789012")
                        .hasRelationship(Application.HasRelationship.NEW.name())
                        .employerAddress("45 Lê Duẩn, Hải Châu, Đà Nẵng").employerPhone("02363822222")
                        .businessIncome("0").rentalIncome("0").incomeSource("freelance").livingExpenses("4000000")
                        .realEstateAssets("0").movableAssets("0").depositAssets("10000000")
                        .referenceName1("Hoang Van Phong").referencePhone1("0901234567").referenceRelation1("parent")
                        .referenceAddress1("12 Trần Phú, Hải Châu, Đà Nẵng").existingCustomer("no")
                        .permanentAddress("12 Trần Phú, Hải Châu, Đà Nẵng").addressLine1("12 Trần Phú, Hải Châu, Đà Nẵng")
                        .city("Hải Châu").state("Đà Nẵng").postalCode("550000").country("vn")
                        .residenceType(Application.ResidenceType.LIVING_WITH_FAMILY.name()).yearsAtAddress("2")
                        .loanType("study-abroad").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Người bảo lãnh + thu nhập sau tốt nghiệp")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.TRANSFER.name())
                        .collateralType(Application.CollateralType.NONE.name()).collateralValue("0").insurancePackage(Application.InsurancePackage.NONE.name())
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000006")
                        .borrowerId("borrower-006").borrowerName("Nguyen Thi Phuong").age(40).dateOfBirth(LocalDate.now().minusYears(40).toString()).gender(Application.Gender.FEMALE.name()).maritalStatus(Application.MaritalStatus.MARRIED.name())
                        .loanProductCode("HL-001").requestedAmount(900_000_000).requestedTenureMonths(180)
                        .purpose("Mua nhà ở cho gia đình 4 người").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.FULL_TIME.name()).employerName("Vingroup JSC").industry("REAL ESTATE")
                        .jobTitle("Senior Project Manager").employmentDurationMonths(14).contractType(Application.ContractType.PERMANENT.name())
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
                        // form fields
                        .nationalId("001084002789").nationalIdIssueDate("2013-03-01")
                        .nationalIdIssuePlace("Bình Dương").email("nguyenthiphuong@vingroup.net").phone("0907654321")
                        .hasRelationship(Application.HasRelationship.NEW.name())
                        .employerAddress("Vinhomes Grand Park, Q9, TP.HCM").employerPhone("02835683368")
                        .businessIncome("0").rentalIncome("3000000").incomeSource("rental").livingExpenses("9000000")
                        .realEstateAssets("1300000000").movableAssets("0").depositAssets("50000000")
                        .referenceName1("Nguyen Van Hoa").referencePhone1("0934567890").referenceRelation1("spouse")
                        .referenceAddress1("56 Lê Hồng Phong, Bình Dương").existingCustomer("no")
                        .permanentAddress("56 Lê Hồng Phong, Thủ Dầu Một, Bình Dương")
                        .addressLine1("56 Lê Hồng Phong, Thủ Dầu Một, Bình Dương")
                        .city("Thủ Dầu Một").state("Bình Dương").postalCode("820000").country("vn")
                        .residenceType(Application.ResidenceType.OWNED.name()).yearsAtAddress("6")
                        .loanType("home").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Lương + thu nhập cho thuê")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.AUTO.name())
                        .collateralType(Application.CollateralType.REAL_ESTATE.name()).collateralValue("1300000000")
                        .collateralAddress("56 Lê Hồng Phong, Thủ Dầu Một, Bình Dương").collateralOwnerType(Application.CollateralOwnerType.BORROWER.name())
                        .insurancePackage(Application.InsurancePackage.B.name()).insurancePaymentMethod(Application.InsurancePaymentMethod.ANNUAL.name())
                        .build(),

                // ── REJECTED ──────────────────────────────────────────────────────

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000007")
                        .borrowerId("borrower-007").borrowerName("Tran Van Giang").age(29).dateOfBirth(LocalDate.now().minusYears(29).toString()).gender(Application.Gender.MALE.name()).maritalStatus(Application.MaritalStatus.SINGLE.name())
                        .loanProductCode("PL-001").requestedAmount(50_000_000).requestedTenureMonths(12)
                        .purpose("Chi tiêu cá nhân").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.SELF_EMPLOYED.name()).employerName("Tự do").industry("HOSPITALITY")
                        .jobTitle("Thiết kế đồ họa tự do").employmentDurationMonths(2).contractType(Application.ContractType.CONSULTANT.name())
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
                        // form fields
                        .nationalId("001095006012").nationalIdIssueDate("2018-07-01")
                        .nationalIdIssuePlace("TP. Hồ Chí Minh").email("tranvangiang@gmail.com").phone("0356012345")
                        .hasRelationship(Application.HasRelationship.NEW.name())
                        .employerAddress("").employerPhone("")
                        .businessIncome("0").rentalIncome("0").incomeSource("freelance").livingExpenses("4000000")
                        .realEstateAssets("0").movableAssets("0").depositAssets("0")
                        .referenceName1("Tran Thi Hong").referencePhone1("0912012345").referenceRelation1("sibling")
                        .referenceAddress1("78 Lý Thường Kiệt, Q11, TP.HCM").existingCustomer("no")
                        .permanentAddress("78 Lý Thường Kiệt, Q11, TP.HCM").addressLine1("78 Lý Thường Kiệt, Q11, TP.HCM")
                        .city("Quận 11").state("TP. Hồ Chí Minh").postalCode("700000").country("vn")
                        .residenceType(Application.ResidenceType.RENTED.name()).yearsAtAddress("1")
                        .loanType("consumer").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Thu nhập tự do")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.TRANSFER.name())
                        .collateralType(Application.CollateralType.NONE.name()).collateralValue("0").insurancePackage(Application.InsurancePackage.NONE.name())
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000008")
                        .borrowerId("borrower-008").borrowerName("Le Thi Huong").age(44).dateOfBirth(LocalDate.now().minusYears(44).toString()).gender(Application.Gender.FEMALE.name()).maritalStatus(Application.MaritalStatus.DIVORCED.name())
                        .loanProductCode("BL-001").requestedAmount(200_000_000).requestedTenureMonths(60)
                        .purpose("Mở rộng kinh doanh quán ăn").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.SELF_EMPLOYED.name()).employerName("Quán ăn Hương Quê").industry("HOSPITALITY")
                        .jobTitle("Chủ quán").employmentDurationMonths(6).contractType(Application.ContractType.CONSULTANT.name())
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
                        // form fields
                        .nationalId("001080012456").nationalIdIssueDate("2009-01-15")
                        .nationalIdIssuePlace("Hà Nội").email("lethihuong@gmail.com").phone("0976543210")
                        .hasRelationship(Application.HasRelationship.NEW.name())
                        .employerAddress("23 Bạch Mai, Hai Bà Trưng, Hà Nội").employerPhone("")
                        .businessIncome("12000000").rentalIncome("0").incomeSource("").livingExpenses("5000000")
                        .realEstateAssets("0").movableAssets("50000000").depositAssets("0")
                        .referenceName1("Le Van Binh").referencePhone1("0902543210").referenceRelation1("sibling")
                        .referenceAddress1("23 Bạch Mai, Hai Bà Trưng, Hà Nội").existingCustomer("no")
                        .permanentAddress("23 Bạch Mai, Hai Bà Trưng, Hà Nội").addressLine1("23 Bạch Mai, Hai Bà Trưng, Hà Nội")
                        .city("Hai Bà Trưng").state("Hà Nội").postalCode("100000").country("vn")
                        .residenceType(Application.ResidenceType.RENTED.name()).yearsAtAddress("2")
                        .loanType("consumer").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Thu nhập kinh doanh")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.TRANSFER.name())
                        .collateralType(Application.CollateralType.NONE.name()).collateralValue("0").insurancePackage(Application.InsurancePackage.NONE.name())
                        .build(),

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000009")
                        .borrowerId("borrower-009").borrowerName("Pham Van Ich").age(55).dateOfBirth(LocalDate.now().minusYears(55).toString()).gender(Application.Gender.MALE.name()).maritalStatus(Application.MaritalStatus.MARRIED.name())
                        .loanProductCode("PDL-001").requestedAmount(20_000_000).requestedTenureMonths(3)
                        .purpose("Chi phí y tế khẩn cấp").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.UNEMPLOYED.name()).employerName("Không").industry("OTHER")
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
                        // form fields
                        .nationalId("001069008901").nationalIdIssueDate("2005-09-01")
                        .nationalIdIssuePlace("Nghệ An").email("phamvanich@gmail.com").phone("0362109876")
                        .hasRelationship(Application.HasRelationship.NEW.name())
                        .employerAddress("").employerPhone("")
                        .businessIncome("0").rentalIncome("0").incomeSource("pension").livingExpenses("3000000")
                        .realEstateAssets("0").movableAssets("0").depositAssets("0")
                        .referenceName1("Pham Thi Lan").referencePhone1("0972109876").referenceRelation1("spouse")
                        .referenceAddress1("15 Quang Trung, TP. Vinh, Nghệ An").existingCustomer("no")
                        .permanentAddress("15 Quang Trung, TP. Vinh, Nghệ An").addressLine1("15 Quang Trung, TP. Vinh, Nghệ An")
                        .city("TP. Vinh").state("Nghệ An").postalCode("460000").country("vn")
                        .residenceType(Application.ResidenceType.OWNED.name()).yearsAtAddress("20")
                        .loanType("consumer").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Trợ cấp xã hội")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.CASH.name())
                        .collateralType(Application.CollateralType.NONE.name()).collateralValue("0").insurancePackage(Application.InsurancePackage.NONE.name())
                        .build(),

                // ── MANUAL REVIEW ─────────────────────────────────────────────────

                LoanApplicationSeed.builder()
                        .applicationNumber("APP-2024-000010")
                        .borrowerId("borrower-010").borrowerName("Nguyen Van Khanh").age(30).dateOfBirth(LocalDate.now().minusYears(30).toString()).gender(Application.Gender.MALE.name()).maritalStatus(Application.MaritalStatus.SINGLE.name())
                        .loanProductCode("PL-001").requestedAmount(150_000_000).requestedTenureMonths(48)
                        .purpose("Đầu tư học tập và nâng cao kỹ năng").channel("CUSTOMER_SELF")
                        .employmentType(Application.EmploymentType.FULL_TIME.name()).employerName("Nam A Bank").industry("FINANCE")
                        .jobTitle("Credit Analyst").employmentDurationMonths(9).contractType(Application.ContractType.PERMANENT.name())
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
                        // form fields
                        .nationalId("001094011345").nationalIdIssueDate("2019-12-01")
                        .nationalIdIssuePlace("TP. Hồ Chí Minh").email("nguyenvankhanh@namabank.com.vn").phone("0358901234")
                        .hasRelationship(Application.HasRelationship.NEW.name())
                        .employerAddress("22 Lê Thị Riêng, Q1, TP.HCM").employerPhone("02838261800")
                        .businessIncome("0").rentalIncome("0").incomeSource("investment").livingExpenses("5000000")
                        .realEstateAssets("0").movableAssets("30000000").depositAssets("50000000")
                        .referenceName1("Nguyen Thi Thu").referencePhone1("0909876543").referenceRelation1("sibling")
                        .referenceAddress1("22 Lê Thị Riêng, Q1, TP.HCM").existingCustomer("no")
                        .permanentAddress("88 Đinh Tiên Hoàng, Bình Thạnh, TP.HCM")
                        .addressLine1("88 Đinh Tiên Hoàng, Bình Thạnh, TP.HCM")
                        .city("Bình Thạnh").state("TP. Hồ Chí Minh").postalCode("700000").country("vn")
                        .residenceType(Application.ResidenceType.RENTED.name()).yearsAtAddress("2")
                        .loanType("consumer").loanMethod(Application.LoanMethod.INSTALLMENT.name())
                        .repaymentSource("Lương hàng tháng")
                        .principalRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name()).interestRepaymentPeriod(LoanProduct.RepaymentFrequency.MONTHLY.name())
                        .principalRepaymentMethod(Application.PrincipalRepaymentMethod.EQUAL.name()).repaymentMethod(Application.RepaymentMethod.AUTO.name())
                        .collateralType(Application.CollateralType.NONE.name()).collateralValue("0").insurancePackage(Application.InsurancePackage.A.name()).insurancePaymentMethod(Application.InsurancePaymentMethod.ANNUAL.name())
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
            } catch (JacksonException e) {
                log.error("Failed to serialize seed case {}: {}", app.getApplicationNumber(), e.getMessage());
            }
        }
        redisTemplate.opsForValue().set(SENTINEL_KEY, "true");
        log.info("Seeded {} demo loan applications to Redis.", cases.size());
    }

    public Set<String> getValue(String key) {
        return redisTemplate.keys("application:APP*");
    }

    public List<LoanApplicationSeed> getSeeder() {
        Set<String> keys = getKeys(APP_KEY + "APP*");
        List<LoanApplicationSeed> result = new java.util.ArrayList<>();
        for (String key : keys) {
            String json = redisTemplate.opsForValue().get(key);
            if (json == null) continue;
            try {
                result.add(objectMapper.readValue(json, LoanApplicationSeed.class));
            } catch (JacksonException e) {
                log.error("Failed to deserialize key {}: {}", key, e.getMessage());
            }
        }
        return result;
    }

    public Set<String> getKeys(String pattern) {
        return redisTemplate.keys(pattern);
    }
}

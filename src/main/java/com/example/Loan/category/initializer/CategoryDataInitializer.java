package com.example.Loan.category.initializer;

import com.example.Loan.category.model.CategoryOption;
import com.example.Loan.category.repository.CategoryOptionRepository;
import com.example.Loan.loan.model.Application;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.product.repository.LoanProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoryDataInitializer implements ApplicationRunner {

    private final CategoryOptionRepository repo;
    private final LoanProductRepository productRepo;

    @Override
    public void run(ApplicationArguments args) {

        // ── Non-enum categories: skip if already seeded ──────────────────
        seed("gender", List.of(
                opt("Nam", Application.Gender.MALE.name(), null),
                opt("Nữ", Application.Gender.FEMALE.name(), null)));

        seed("bidv_relationship", List.of(
                opt("Đã vay vốn tại BIDV", Application.HasRelationship.EXISTING.name(), null),
                opt("Chưa vay vốn tại BIDV", Application.HasRelationship.NEW.name(), null)));

        seed("income_source", List.of(
                opt("Cho thuê tài sản", "rental", null),
                opt("Đầu tư tài chính", "investment", null),
                opt("Làm thêm", "freelance", null),
                opt("Lương hưu", "pension", null),
                opt("Khác", "other", null)));

        seed("relation", List.of(
                opt("Cha/Mẹ", "parent", null),
                opt("Anh/Chị/Em", "sibling", null),
                opt("Vợ/Chồng", "spouse", null),
                opt("Bạn bè", "friend", null),
                opt("Đồng nghiệp", "colleague", null),
                opt("Khác", "other", null)));

        seed("yes_no", List.of(
                opt("Có", "yes", null),
                opt("Không", "no", null)));

        seed("country", List.of(
                opt("Việt Nam", "vn", null),
                opt("Khác", "other", null)));

        seed("loan_type", List.of(
                opt("Vay mua ô tô", "auto", null),
                opt("Vay mua nhà/đất", "home", null),
                opt("Vay du học", "study-abroad", null),
                opt("Tiêu dùng khác", "consumer", null)));

        seed("loan_method", List.of(
                opt("Theo món",       Application.LoanMethod.INSTALLMENT.name(),  null),
                opt("Theo hạn mức",   Application.LoanMethod.CREDIT_LINE.name(),  null),
                opt("Thấu chi",       Application.LoanMethod.OVERDRAFT.name(),    null)));

        seed("loan_term", List.of(
                opt("12 tháng", "12", null),
                opt("24 tháng", "24", null),
                opt("36 tháng", "36", null),
                opt("48 tháng", "48", null),
                opt("60 tháng", "60", null),
                opt("84 tháng", "84", null),
                opt("96 tháng", "96", null),
                opt("120 tháng", "120", null),
                opt("180 tháng", "180", null),
                opt("240 tháng", "240", null)));

        seed("principal_repayment_method", List.of(
                opt("Trả đều",       Application.PrincipalRepaymentMethod.EQUAL.name(),              null),
                opt("Trả góp",       Application.PrincipalRepaymentMethod.INSTALLMENT_METHOD.name(), null),
                opt("Trả linh hoạt", Application.PrincipalRepaymentMethod.FLEXIBLE.name(),           null)));

        seed("repayment_method", List.of(
                opt("Nộp tiền mặt", Application.RepaymentMethod.CASH.name(), null),
                opt("Chuyển khoản", Application.RepaymentMethod.TRANSFER.name(), null),
                opt("Tự động trừ tài khoản", Application.RepaymentMethod.AUTO.name(), null)));

        seed("collateral_type", List.of(
                opt("Bất động sản",           Application.CollateralType.REAL_ESTATE.name(), null),
                opt("Phương tiện vận tải",    Application.CollateralType.VEHICLE.name(),    null),
                opt("Tiền gửi",               Application.CollateralType.DEPOSIT.name(),    null),
                opt("Chứng khoán",            Application.CollateralType.SECURITIES.name(), null),
                opt("Không có",               Application.CollateralType.NONE.name(),       null)));

        seed("collateral_owner_type", List.of(
                opt("Bên vay",                   Application.CollateralOwnerType.BORROWER.name(),     null),
                opt("Vợ/Chồng bên vay",           Application.CollateralOwnerType.SPOUSE.name(),       null),
                opt("Bên vay và đồng chủ sở hữu", Application.CollateralOwnerType.CO_OWNER.name(),    null),
                opt("Bên thứ ba",                 Application.CollateralOwnerType.THIRD_PARTY.name(),  null)));

        seed("insurance_package", List.of(
                opt("Gói A (Tai nạn tối đa 1 tỷ, ốm đau 50%)",   Application.InsurancePackage.A.name(),    null),
                opt("Gói B (Tai nạn tối đa 1 tỷ, ốm đau 100%)",  Application.InsurancePackage.B.name(),    null),
                opt("Không tham gia",                               Application.InsurancePackage.NONE.name(), null)));

        seed("insurance_payment_method", List.of(
                opt("Trả 1 lần toàn bộ phí (giảm 10%)", Application.InsurancePaymentMethod.LUMP_SUM.name(), null),
                opt("Trả từng năm",                      Application.InsurancePaymentMethod.ANNUAL.name(),   null)));

        // ── Enum-backed categories: always delete + reinitialize ──────────

        seed("marital_status", List.of(
                opt("Độc thân",       Application.MaritalStatus.SINGLE.name(),    null),
                opt("Đã kết hôn",     Application.MaritalStatus.MARRIED.name(),   null),
                opt("Đã ly hôn",      Application.MaritalStatus.DIVORCED.name(),  null),
                opt("Góa",            Application.MaritalStatus.WIDOWED.name(),   null),
                opt("Ly thân",        Application.MaritalStatus.SEPARATED.name(), null)));

        seed("employment_status", List.of(
                opt("Toàn thời gian",  Application.EmploymentType.FULL_TIME.name(),     null),
                opt("Bán thời gian",   Application.EmploymentType.PART_TIME.name(),     null),
                opt("Tự kinh doanh",   Application.EmploymentType.SELF_EMPLOYED.name(), null),
                opt("Freelancer",      Application.EmploymentType.FREELANCER.name(),    null),
                opt("Hợp đồng",        Application.EmploymentType.CONTRACT.name(),      null),
                opt("Đã nghỉ hưu",     Application.EmploymentType.RETIRED.name(),       null),
                opt("Sinh viên",       Application.EmploymentType.STUDENT.name(),       null),
                opt("Thất nghiệp",     Application.EmploymentType.UNEMPLOYED.name(),    null),
                opt("Nội trợ",         Application.EmploymentType.HOMEMAKER.name(),     null)));

        seed("residence_type", List.of(
                opt("Sở hữu",                Application.ResidenceType.OWNED.name(),                null),
                opt("Đang thế chấp",          Application.ResidenceType.MORTGAGED.name(),            null),
                opt("Thuê",                   Application.ResidenceType.RENTED.name(),               null),
                opt("Sống với bố mẹ",         Application.ResidenceType.LIVING_WITH_PARENTS.name(),  null),
                opt("Sống với gia đình",      Application.ResidenceType.LIVING_WITH_FAMILY.name(),   null),
                opt("Do công ty cung cấp",    Application.ResidenceType.COMPANY_PROVIDED.name(),     null),
                opt("Khác",                   Application.ResidenceType.OTHER.name(),                null)));

        seed("repayment_period", List.of(
                opt("Hàng ngày",           LoanProduct.RepaymentFrequency.DAILY.name(),         null),
                opt("Hàng tuần",           LoanProduct.RepaymentFrequency.WEEKLY.name(),        null),
                opt("2 tuần/lần",          LoanProduct.RepaymentFrequency.BIWEEKLY.name(),      null),
                opt("Hàng tháng",          LoanProduct.RepaymentFrequency.MONTHLY.name(),       null),
                opt("Hàng quý",            LoanProduct.RepaymentFrequency.QUARTERLY.name(),     null),
                opt("6 tháng/lần",         LoanProduct.RepaymentFrequency.SEMI_ANNUALLY.name(), null),
                opt("Hàng năm",            LoanProduct.RepaymentFrequency.ANNUALLY.name(),      null),
                opt("Trả một lần cuối kỳ", LoanProduct.RepaymentFrequency.BULLET.name(),        null)));

        seed("interest_repayment_period", List.of(
                opt("Hàng tháng", LoanProduct.RepaymentFrequency.MONTHLY.name(),   null),
                opt("Hàng quý",   LoanProduct.RepaymentFrequency.QUARTERLY.name(), null)));

        seed("contract_type", List.of(
                opt("Hợp đồng không xác định thời hạn", Application.ContractType.PERMANENT.name(),  null),
                opt("Hợp đồng xác định thời hạn",       Application.ContractType.FIXED_TERM.name(), null),
                opt("Hợp đồng thử việc",                Application.ContractType.PROBATION.name(),  null),
                opt("Hợp đồng theo mùa vụ",             Application.ContractType.SEASONAL.name(),   null),
                opt("Hợp đồng tư vấn",                  Application.ContractType.CONSULTANT.name(), null)));

        seed("education_level", List.of(
                opt("Tiểu học",            Application.EducationLevel.PRIMARY.name(),     null),
                opt("Trung học cơ sở",     Application.EducationLevel.SECONDARY.name(),   null),
                opt("Trung học phổ thông", Application.EducationLevel.HIGH_SCHOOL.name(), null),
                opt("Trung cấp nghề",      Application.EducationLevel.VOCATIONAL.name(),  null),
                opt("Cao đẳng",            Application.EducationLevel.COLLEGE.name(),     null),
                opt("Đại học",             Application.EducationLevel.BACHELOR.name(),    null),
                opt("Thạc sĩ",            Application.EducationLevel.MASTER.name(),      null),
                opt("Tiến sĩ",            Application.EducationLevel.DOCTORATE.name(),   null),
                opt("Khác",                Application.EducationLevel.OTHER.name(),       null)));

        seed("loan_products", getProducts());
    }



    private List<CategoryOption> getProducts() {
        List<LoanProduct> loanProducts = productRepo.findAll();
        return loanProducts.stream()
                .map(product -> opt(product.getProductName(), product.getProductCode(), product.getDescription()))
                .toList();
    }

    /** Skip if this categoryId already has rows (non-enum categories). */
    private void seed(String categoryId, List<CategoryOption> options) {
        if (repo.existsByCategoryId(categoryId)) return;
        options.forEach(o -> o.setCategoryId(categoryId));
        repo.saveAll(options);
    }

    /** Delete all rows for this categoryId then re-insert (enum-backed categories). */
//    @Transactional
//    private void reseedEnum(String categoryId, List<CategoryOption> options) {
//        repo.deleteByCategoryId(categoryId);
//        options.forEach(o -> o.setCategoryId(categoryId));
//        repo.saveAll(options);
//    }

    private CategoryOption opt(String title, String code, String description) {
        return CategoryOption.builder()
                .title(title)
                .code(code)
                .description(description)
                .build();
    }
}

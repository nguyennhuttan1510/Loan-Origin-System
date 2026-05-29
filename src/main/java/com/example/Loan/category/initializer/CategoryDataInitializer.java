package com.example.Loan.category.initializer;

import com.example.Loan.category.model.CategoryOption;
import com.example.Loan.category.repository.CategoryOptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoryDataInitializer implements ApplicationRunner {

    private final CategoryOptionRepository repo;

    @Override
    public void run(ApplicationArguments args) {
        seed("gender", List.of(
                opt("Nam", "male", null),
                opt("Nữ", "female", null)));

        seed("marital_status", List.of(
                opt("Độc thân", "single", null),
                opt("Đã kết hôn", "married", null),
                opt("Ly hôn", "divorced", null),
                opt("Góa", "widowed", null)));

        seed("bidv_relationship", List.of(
                opt("Đã vay vốn tại BIDV", "existing", null),
                opt("Chưa vay vốn tại BIDV", "new", null)));

        seed("employment_status", List.of(
                opt("Làm công ăn lương", "employed", null),
                opt("Tự kinh doanh", "self-employed", null),
                opt("Chủ doanh nghiệp", "business-owner", null),
                opt("Về hưu", "retired", null),
                opt("Không có việc làm", "unemployed", null)));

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

        seed("residence_type", List.of(
                opt("Nhà riêng", "owned", null),
                opt("Nhà thuê", "rented", null),
                opt("Ở cùng gia đình", "family", null),
                opt("Khác", "other", null)));

        seed("loan_type", List.of(
                opt("Vay mua ô tô", "auto", null),
                opt("Vay mua nhà/đất", "home", null),
                opt("Vay du học", "study-abroad", null),
                opt("Tiêu dùng khác", "consumer", null)));

        seed("loan_method", List.of(
                opt("Theo món", "installment", null),
                opt("Theo hạn mức", "credit-line", null),
                opt("Thấu chi", "overdraft", null)));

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

        seed("repayment_period", List.of(
                opt("Hàng tháng", "monthly", null),
                opt("Hàng quý", "quarterly", null),
                opt("Bán niên", "semi-annual", null),
                opt("Hàng năm", "annual", null)));

        seed("interest_repayment_period", List.of(
                opt("Hàng tháng", "monthly", null),
                opt("Hàng quý", "quarterly", null)));

        seed("principal_repayment_method", List.of(
                opt("Trả đều", "equal", null),
                opt("Trả góp", "installment", null),
                opt("Trả linh hoạt", "flexible", null)));

        seed("repayment_method", List.of(
                opt("Nộp tiền mặt", "cash", null),
                opt("Chuyển khoản", "transfer", null),
                opt("Tự động trừ tài khoản", "auto-debit", null)));

        seed("collateral_type", List.of(
                opt("Bất động sản", "real-estate", null),
                opt("Phương tiện vận tải", "vehicle", null),
                opt("Tiền gửi", "deposit", null),
                opt("Chứng khoán", "securities", null),
                opt("Không có", "none", null)));

        seed("collateral_owner_type", List.of(
                opt("Bên vay", "borrower", null),
                opt("Vợ/Chồng bên vay", "spouse", null),
                opt("Bên vay và đồng chủ sở hữu", "co-owner", null),
                opt("Bên thứ ba", "third-party", null)));

        seed("insurance_package", List.of(
                opt("Gói A (Tai nạn tối đa 1 tỷ, ốm đau 50%)", "A", null),
                opt("Gói B (Tai nạn tối đa 1 tỷ, ốm đau 100%)", "B", null),
                opt("Không tham gia", "none", null)));

        seed("insurance_payment_method", List.of(
                opt("Trả 1 lần toàn bộ phí (giảm 10%)", "lump-sum", null),
                opt("Trả từng năm", "annual", null)));
    }

    private void seed(String categoryId, List<CategoryOption> options) {
        if (repo.existsByCategoryId(categoryId)) return;
        options.forEach(o -> o.setCategoryId(categoryId));
        repo.saveAll(options);
    }

    private CategoryOption opt(String title, String code, String description) {
        return CategoryOption.builder()
                .title(title)
                .code(code)
                .description(description)
                .build();
    }
}

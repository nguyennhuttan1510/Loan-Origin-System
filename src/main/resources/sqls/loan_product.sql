-- =====================================================
-- 10 SẢN PHẨM VAY PHỔ BIẾN TẠI VIỆT NAM
-- =====================================================

-- 1. VAY TIÊU DÙNG CÁ NHÂN (Personal Loan - Unsecured)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required, min_guarantors_required,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'PL-001',
             'Vay Tiêu Dùng Tín Chấp',
             'Sản phẩm vay tiêu dùng không cần tài sản đảm bảo, thủ tục đơn giản, giải ngân nhanh chóng trong 24h. Phù hợp cho nhu cầu chi tiêu cá nhân, mua sắm, du lịch.',
             'PERSONAL_LOAN',
             5000000, 500000000, 1000000,
             18.00, 24.00, 20.00,
             'FIXED', 'REDUCING_BALANCE',
             6, 60, 24,
             'MONTHLY',
             2.00, 0, 0.05, 1.00,
             500000, 0.5,
             false, false, 0,
             10000000, 650, 22, 60, 6,
             true, true,
             '["IDENTITY_CARD","INCOME_PROOF","BANK_STATEMENT","EMPLOYMENT_CERTIFICATE"]',
             NULL,
             3, 100, 'ACTIVE',
             'Khách hàng phải có thu nhập ổn định từ 10 triệu/tháng. Lãi suất cố định trong suốt thời gian vay.',
             NOW(), NOW()) ON CONFLICT (product_code) DO NOTHING;

-- 2. VAY MUA NHÀ (Home Loan)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required, max_ltv_ratio,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'HL-001',
             'Vay Mua Nhà Ở',
             'Gói vay ưu đãi dành cho khách hàng có nhu cầu mua nhà ở, căn hộ chung cư. Lãi suất thấp, thời gian vay lên đến 25 năm. Hỗ trợ vay tối đa 80% giá trị bất động sản.',
             'HOME_LOAN',
             100000000, 5000000000, 10000000,
             8.50, 12.00, 9.50,
             'HYBRID', 'REDUCING_BALANCE',
             60, 300, 240,
             'MONTHLY',
             1.00, 0, 0.03, 2.00,
             1000000, 0.3,
             true, false, 80.00,
             15000000, 700, 21, 65, 12,
             true, true,
             '["IDENTITY_CARD","HOUSEHOLD_REGISTRATION","INCOME_PROOF","BANK_STATEMENT","EMPLOYMENT_CERTIFICATE","TAX_RETURN","MARRIAGE_CERTIFICATE"]',
             '["REAL_ESTATE"]',
             2, 95, 'ACTIVE',
             'Lãi suất ưu đãi cố định 2 năm đầu, sau đó áp dụng lãi suất thả nổi. Tài sản mua phải thế chấp cho ngân hàng.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- 3. VAY MUA Ô TÔ (Car Loan)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required, max_ltv_ratio,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'CL-001',
             'Vay Mua Xe Ô Tô',
             'Sản phẩm vay mua xe ô tô mới hoặc đã qua sử dụng. Thủ tục nhanh gọn, giải ngân trong 3 ngày. Hỗ trợ vay tối đa 80% giá trị xe.',
             'CAR_LOAN',
             50000000, 2000000000, 5000000,
             10.00, 14.00, 11.50,
             'FIXED', 'REDUCING_BALANCE',
             12, 84, 60,
             'MONTHLY',
             1.50, 0, 0.05, 1.50,
             800000, 1.0,
             true, false, 80.00,
             12000000, 650, 21, 65, 6,
             true, true,
             '["IDENTITY_CARD","INCOME_PROOF","BANK_STATEMENT","EMPLOYMENT_CERTIFICATE","VEHICLE_REGISTRATION"]',
             '["VEHICLE"]',
             2, 90, 'ACTIVE',
             'Xe mua phải đăng ký thế chấp cho ngân hàng. Bắt buộc mua bảo hiểm vật chất và trách nhiệm dân sự.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- 4. VAY KINH DOANH SME (Business Loan)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required, min_guarantors_required,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'BL-001',
             'Vay Kinh Doanh SME',
             'Gói vay dành cho doanh nghiệp SME, hộ kinh doanh cá thể. Hỗ trợ vốn lưu động, mua sắm trang thiết bị, mở rộng kinh doanh. Thời gian vay linh hoạt.',
             'BUSINESS_LOAN',
             50000000, 3000000000, 10000000,
             12.00, 18.00, 14.00,
             'FLOATING', 'REDUCING_BALANCE',
             12, 120, 60,
             'MONTHLY',
             2.00, 0, 0.05, 1.00,
             1000000, 0,
             true, true, 1,
             20000000, 680, 25, 65, 12,
             true, true,
             '["IDENTITY_CARD","BUSINESS_LICENSE","INCOME_PROOF","TAX_RETURN","BANK_STATEMENT","PROPERTY_DEED"]',
             '["REAL_ESTATE","MACHINERY","INVENTORY"]',
             3, 85, 'ACTIVE',
             'Dành cho doanh nghiệp đã hoạt động tối thiểu 1 năm. Yêu cầu báo cáo tài chính và kế hoạch kinh doanh.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- 5. VAY HỌC TẬP (Education Loan)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required, min_guarantors_required,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'EL-001',
             'Vay Học Tập - Du Học',
             'Hỗ trợ tài chính cho học sinh, sinh viên theo học đại học, sau đại học trong nước và ngoài nước. Ân hạn nợ gốc trong thời gian học tập.',
             'EDUCATION_LOAN',
             20000000, 1000000000, 5000000,
             8.00, 12.00, 9.00,
             'FIXED', 'REDUCING_BALANCE',
             24, 180, 96,
             'MONTHLY',
             1.00, 0, 0.03, 0,
             300000, 0,
             false, true, 2,
             8000000, 600, 18, 35, 0,
             false, true,
             '["IDENTITY_CARD","ADMISSION_LETTER","TRANSCRIPT","GUARANTOR_INCOME_PROOF"]',
             NULL,
             1, 80, 'ACTIVE',
             'Ân hạn nợ gốc trong thời gian học. Sinh viên bắt đầu trả nợ sau khi tốt nghiệp 6 tháng.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- 6. VAY NGẮN HẠN - PAYDAY (Payday Loan)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'PDL-001',
             'Vay Ngắn Hạn Nhanh',
             'Giải pháp tài chính nhanh chóng cho nhu cầu cấp bách. Giải ngân trong 1 giờ, hoàn toàn online. Phù hợp cho chi phí đột xuất, khẩn cấp.',
             'PAYDAY_LOAN',
             1000000, 30000000, 500000,
             36.00, 48.00, 42.00,
             'FIXED', 'FLAT_RATE',
             1, 6, 3,
             'MONTHLY',
             3.00, 0, 0.10, 0,
             0, 0,
             false, false,
             5000000, 600, 20, 55, 3,
             true, true,
             '["IDENTITY_CARD","BANK_STATEMENT"]',
             NULL,
             1, 70, 'ACTIVE',
             'Duyệt tự động 100% online. Lãi suất cao hơn do không yêu cầu tài sản đảm bảo và thời gian vay ngắn.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- 7. VAY VÀNG (Gold Loan)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required, max_ltv_ratio,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'GL-001',
             'Vay Cầm Vàng',
             'Vay nhanh bằng vàng trang sức, vàng miếng. Lãi suất ưu đãi, thủ tục đơn giản, giải ngân tức thì. Cho vay tối đa 85% giá trị vàng.',
             'GOLD_LOAN',
             5000000, 500000000, 1000000,
             12.00, 16.00, 13.50,
             'FIXED', 'FLAT_RATE',
             1, 12, 6,
             'MONTHLY',
             1.00, 0, 0.05, 0,
             200000, 0.2,
             true, false, 85.00,
             0, 0, 18, 70, 0,
             false, true,
             '["IDENTITY_CARD"]',
             '["GOLD"]',
             5, 75, 'ACTIVE',
             'Vàng phải từ 99.99% trở lên. Định giá theo giá vàng SJC tại thời điểm giao dịch.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- 8. VỐN LƯU ĐỘNG DOANH NGHIỆP (Working Capital)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'WC-001',
             'Vốn Lưu Động Doanh Nghiệp',
             'Hỗ trợ vốn lưu động ngắn hạn cho doanh nghiệp. Giải ngân linh hoạt theo nhu cầu thực tế. Lãi suất cạnh tranh, có thể tái tục.',
             'WORKING_CAPITAL',
             100000000, 5000000000, 10000000,
             10.00, 15.00, 12.00,
             'FLOATING', 'REDUCING_BALANCE',
             3, 24, 12,
             'MONTHLY',
             1.50, 0, 0.05, 0,
             1000000, 0,
             true, false,
             0, 680, 25, 70, 24,
             true, true,
             '["BUSINESS_LICENSE","TAX_RETURN","FINANCIAL_STATEMENTS","BANK_STATEMENT","ACCOUNTS_RECEIVABLE"]',
             '["ACCOUNTS_RECEIVABLE","INVENTORY","MACHINERY"]',
             2, 85, 'ACTIVE',
             'Dành cho doanh nghiệp có doanh thu ổn định. Có thể tái tục khoản vay khi đáo hạn.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- 9. VAY SỬA CHỮA NHÀ (Renovation Loan)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required, max_ltv_ratio,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'RL-001',
             'Vay Sửa Chữa - Cải Tạo Nhà',
             'Hỗ trợ tài chính cho nhu cầu sửa chữa, cải tạo, nâng cấp nhà ở. Thủ tục đơn giản, lãi suất ưu đãi. Giải ngân theo tiến độ thi công.',
             'RENOVATION_LOAN',
             20000000, 500000000, 5000000,
             11.00, 15.00, 12.50,
             'FIXED', 'REDUCING_BALANCE',
             12, 84, 60,
             'MONTHLY',
             1.50, 0, 0.05, 1.00,
             500000, 0,
             true, false, 70.00,
             10000000, 650, 22, 65, 6,
             true, true,
             '["IDENTITY_CARD","PROPERTY_DEED","INCOME_PROOF","RENOVATION_QUOTATION","BANK_STATEMENT"]',
             '["REAL_ESTATE"]',
             1, 70, 'ACTIVE',
             'Bất động sản sửa chữa phải có sổ đỏ hợp lệ. Giải ngân theo từng giai đoạn thi công.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- 10. VAY P2P - NGANG HÀNG (P2P Loan)
INSERT INTO loan_products (
    product_code, product_name, description, loan_type,
    min_loan_amount, max_loan_amount, loan_amount_multiple,
    min_interest_rate, max_interest_rate, default_interest_rate,
    interest_rate_type, interest_calculation_method,
    min_tenure_months, max_tenure_months, default_tenure_months,
    default_repayment_frequency,
    processing_fee_percent, processing_fee_fixed, late_fee_percent, prepayment_fee_percent,
    document_fee, insurance_fee_percent,
    collateral_required, guarantor_required,
    min_income_required, min_credit_score, min_age, max_age, min_employment_months,
    income_verification_required, allow_prepayment,
    required_documents, accepted_collateral_types,
    max_active_loans_per_customer, display_priority, status,
    terms_and_conditions,
    created_at, updated_at
) VALUES (
             'P2P-001',
             'Vay P2P - Ngang Hàng',
             'Nền tảng kết nối người vay và người cho vay cá nhân. Lãi suất cạnh tranh, quy trình 100% online. Duyệt tự động bằng AI, giải ngân trong 24h.',
             'P2P_LOAN',
             10000000, 300000000, 1000000,
             15.00, 22.00, 18.00,
             'FIXED', 'REDUCING_BALANCE',
             6, 36, 18,
             'MONTHLY',
             2.50, 0, 0.08, 0,
             0, 0.5,
             false, false,
             8000000, 620, 20, 55, 6,
             true, true,
             '["IDENTITY_CARD","INCOME_PROOF","BANK_STATEMENT"]',
             NULL,
             2, 75, 'ACTIVE',
             'Lãi suất do thị trường quyết định. Nền tảng thu phí dịch vụ từ cả người vay và người cho vay.',
             NOW(), NOW()
         ) ON CONFLICT (product_code) DO NOTHING;

-- =====================================================
-- SUMMARY OF 10 LOAN PRODUCTS
-- =====================================================
/*
1. PL-001:  Vay Tiêu Dùng Tín Chấp        | 5-500 triệu    | 18-24%/năm | 6-60 tháng
2. HL-001:  Vay Mua Nhà Ở                 | 100tr-5 tỷ     | 8.5-12%    | 5-25 năm
3. CL-001:  Vay Mua Xe Ô Tô               | 50-2000 triệu  | 10-14%     | 1-7 năm
4. BL-001:  Vay Kinh Doanh SME            | 50tr-3 tỷ      | 12-18%     | 1-10 năm
5. EL-001:  Vay Học Tập - Du Học          | 20-1000 triệu  | 8-12%      | 2-15 năm
6. PDL-001: Vay Ngắn Hạn Nhanh            | 1-30 triệu     | 36-48%     | 1-6 tháng
7. GL-001:  Vay Cầm Vàng                  | 5-500 triệu    | 12-16%     | 1-12 tháng
8. WC-001:  Vốn Lưu Động Doanh Nghiệp     | 100tr-5 tỷ     | 10-15%     | 3-24 tháng
9. RL-001:  Vay Sửa Chữa - Cải Tạo Nhà    | 20-500 triệu   | 11-15%     | 1-7 năm
10. P2P-001: Vay P2P - Ngang Hàng         | 10-300 triệu   | 15-22%     | 6-36 tháng
*/
package com.demo.commission.mock;

import com.demo.commission.domain.*;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
public class MockDatabase {

    public List<PolicyConfig> policies() {
        return List.of(
                new PolicyConfig(
                        1L,
                        "CTV_SERVICE_FEE_2025",
                        "Chính sách thưởng CTV/Dịch vụ NNXX 2025",
                        "CORE",
                        "EXCLUSIVE",
                        "SERVICE_FEE",
                        "Chính sách thưởng CTV theo đơn và Agency theo đầu việc",
                        LocalDate.of(2025, 7, 1),
                        LocalDate.of(2099, 12, 31),
                        1,
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                )
        );
    }

    public List<PolicyAssignmentConfig> policyAssignments() {
        return List.of(
                new PolicyAssignmentConfig(
                        1L,
                        1L,
                        "RECEIVER_TYPE",
                        "IN",
                        "CTV,AGENCY",
                        LocalDate.of(2025, 7, 1),
                        LocalDate.of(2099, 12, 31),
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                )
        );
    }

    public List<FormulaConfig> formulas() {
        return List.of(
                new FormulaConfig(
                        1L,
                        "F_PREMIUM_RATE",
                        "Premium x Rate",
                        "PREMIUM_EX_TAX * RATE",
                        "Tính theo phí bảo hiểm trước thuế nhân rate",
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                ),
                new FormulaConfig(
                        2L,
                        "F_FIXED_AMOUNT",
                        "Fixed Amount",
                        "FIXED_AMOUNT",
                        "Tính số tiền cố định từ tier",
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                )
        );
    }

    public List<CommissionRuleConfig> rules() {
        return List.of(
                new CommissionRuleConfig(
                        1L,
                        1L,
                        "CTV_REFERRAL_FEE",
                        "Hoa hồng CTV giới thiệu đơn thành công",
                        "BASE",
                        1L,
                        "CTV",
                        1,
                        true,
                        null,
                        "COMMISSION",
                        null,
                        100,
                        true,
                        "REALTIME",
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                ),
                new CommissionRuleConfig(
                        2L,
                        1L,
                        "AGENCY_TASK_1_FEE",
                        "Phí Agency hoàn thành công việc 1",
                        "BASE",
                        1L,
                        "AGENCY",
                        2,
                        true,
                        null,
                        "COMMISSION",
                        null,
                        90,
                        true,
                        "REALTIME",
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                ),
                new CommissionRuleConfig(
                        3L,
                        1L,
                        "AGENCY_TASK_12_FEE",
                        "Phí Agency hoàn thành công việc 1 và 2",
                        "BASE",
                        1L,
                        "AGENCY",
                        3,
                        true,
                        null,
                        "COMMISSION",
                        null,
                        80,
                        true,
                        "REALTIME",
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                ),
                new CommissionRuleConfig(
                        4L,
                        1L,
                        "AGENCY_TASK_123_DONG_BAC_TIER",
                        "Phí Agency Đồng/Bạc theo mốc tổng phí",
                        "BONUS",
                        2L,
                        "AGENCY",
                        4,
                        true,
                        null,
                        "COMMISSION",
                        null,
                        70,
                        true,
                        "BATCH",
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                ),
                new CommissionRuleConfig(
                        5L,
                        1L,
                        "AGENCY_TASK_123_DONG_BAC_MIN",
                        "Phí Agency Đồng/Bạc không đạt mốc",
                        "BONUS",
                        1L,
                        "AGENCY",
                        5,
                        true,
                        null,
                        "COMMISSION",
                        null,
                        60,
                        true,
                        "BATCH",
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                ),
                new CommissionRuleConfig(
                        6L,
                        1L,
                        "AGENCY_TASK_123_VANG",
                        "Phí Agency Vàng",
                        "BONUS",
                        1L,
                        "AGENCY",
                        6,
                        true,
                        null,
                        "COMMISSION",
                        null,
                        50,
                        true,
                        "BATCH",
                        "ACTIVE",
                        "2025-07-01 00:00:00",
                        "2025-07-01 00:00:00"
                )
        );
    }

    public List<RuleConditionConfig> ruleConditions() {
        return List.of(
                new RuleConditionConfig(1L, 1L, "RECEIVER_TYPE", "=", "CTV", "CONSTANT", null, 1, 1, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(2L, 1L, "TASK_CODE", "=", "REFERRAL", "CONSTANT", null, 1, 2, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(3L, 1L, "ORDER_STATUS", "=", "SUCCESS", "CONSTANT", null, 1, 3, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(4L, 1L, "CERTIFICATE_ISSUED", "=", "true", "CONSTANT", null, 1, 4, null, "2025-07-01", "2025-07-01"),

                new RuleConditionConfig(5L, 2L, "RECEIVER_TYPE", "=", "AGENCY", "CONSTANT", null, 1, 1, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(6L, 2L, "TASK_CODE", "=", "TASK_1", "CONSTANT", null, 1, 2, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(7L, 2L, "ORDER_STATUS", "=", "SUCCESS", "CONSTANT", null, 1, 3, null, "2025-07-01", "2025-07-01"),

                new RuleConditionConfig(8L, 3L, "RECEIVER_TYPE", "=", "AGENCY", "CONSTANT", null, 1, 1, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(9L, 3L, "TASK_CODE", "=", "TASK_1_2", "CONSTANT", null, 1, 2, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(10L, 3L, "ORDER_STATUS", "=", "SUCCESS", "CONSTANT", null, 1, 3, null, "2025-07-01", "2025-07-01"),

                new RuleConditionConfig(11L, 4L, "RECEIVER_TYPE", "=", "AGENCY", "CONSTANT", null, 1, 1, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(12L, 4L, "TASK_CODE", "=", "TASK_1_2_3", "CONSTANT", null, 1, 2, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(13L, 4L, "RECEIVER_RANK", "IN", "DONG,BAC", "CONSTANT", null, 1, 3, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(14L, 4L, "MONTHLY_TOTAL_PREMIUM", ">=", "25000000", "CONSTANT", null, 1, 4, null, "2025-07-01", "2025-07-01"),

                new RuleConditionConfig(15L, 5L, "RECEIVER_TYPE", "=", "AGENCY", "CONSTANT", null, 1, 1, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(16L, 5L, "TASK_CODE", "=", "TASK_1_2_3", "CONSTANT", null, 1, 2, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(17L, 5L, "RECEIVER_RANK", "IN", "DONG,BAC", "CONSTANT", null, 1, 3, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(18L, 5L, "MONTHLY_TOTAL_PREMIUM", "<", "25000000", "CONSTANT", null, 1, 4, null, "2025-07-01", "2025-07-01"),

                new RuleConditionConfig(19L, 6L, "RECEIVER_TYPE", "=", "AGENCY", "CONSTANT", null, 1, 1, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(20L, 6L, "TASK_CODE", "=", "TASK_1_2_3", "CONSTANT", null, 1, 2, "AND", "2025-07-01", "2025-07-01"),
                new RuleConditionConfig(21L, 6L, "RECEIVER_RANK", "=", "VANG", "CONSTANT", null, 1, 3, null, "2025-07-01", "2025-07-01")
        );
    }

    public List<RuleParameterConfig> ruleParameters() {
        return List.of();
    }

    public List<TierConfig> tiers() {
        return List.of(
                new TierConfig(1L, 4L, "MONTHLY_TOTAL_PREMIUM", new BigDecimal("25000000"), new BigDecimal("49999999"), "FIXED_AMOUNT", new BigDecimal("1000000"), 5, "ACTIVE", "2025-07-01", "2025-07-01"),
                new TierConfig(2L, 4L, "MONTHLY_TOTAL_PREMIUM", new BigDecimal("50000000"), new BigDecimal("99999999"), "FIXED_AMOUNT", new BigDecimal("2000000"), 4, "ACTIVE", "2025-07-01", "2025-07-01"),
                new TierConfig(3L, 4L, "MONTHLY_TOTAL_PREMIUM", new BigDecimal("100000000"), new BigDecimal("199999999"), "FIXED_AMOUNT", new BigDecimal("4000000"), 3, "ACTIVE", "2025-07-01", "2025-07-01"),
                new TierConfig(4L, 4L, "MONTHLY_TOTAL_PREMIUM", new BigDecimal("200000000"), new BigDecimal("259999999"), "FIXED_AMOUNT", new BigDecimal("7000000"), 2, "ACTIVE", "2025-07-01", "2025-07-01"),
                new TierConfig(5L, 4L, "MONTHLY_TOTAL_PREMIUM", new BigDecimal("260000000"), null, "FIXED_AMOUNT", new BigDecimal("8000000"), 1, "ACTIVE", "2025-07-01", "2025-07-01")
        );
    }

    public List<RateMatrixConfig> rateMatrices() {
        return List.of(
                new RateMatrixConfig(1L, 1L, "REF_TNDS_XE_MAY", "CTV giới thiệu TNDS xe máy", "CTV", null, "TNDS_XE_MAY", null, null, "REFERRAL", "CTV", new BigDecimal("0.50"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),
                new RateMatrixConfig(2L, 1L, "REF_TNDS_O_TO", "CTV giới thiệu TNDS ô tô", "CTV", null, "TNDS_O_TO", null, null, "REFERRAL", "CTV", new BigDecimal("0.50"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),
                new RateMatrixConfig(3L, 1L, "REF_VAT_CHAT_XE", "CTV giới thiệu vật chất xe", "CTV", null, "VAT_CHAT_XE", null, null, "REFERRAL", "CTV", new BigDecimal("0.15"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),

                new RateMatrixConfig(4L, 2L, "TASK1_TNDS_XE_MAY", "Agency task 1 TNDS xe máy", "AGENCY", null, "TNDS_XE_MAY", null, null, "TASK_1", "AGENCY", new BigDecimal("0.01"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),
                new RateMatrixConfig(5L, 2L, "TASK1_TNDS_O_TO", "Agency task 1 TNDS ô tô", "AGENCY", null, "TNDS_O_TO", null, null, "TASK_1", "AGENCY", new BigDecimal("0.01"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),

                new RateMatrixConfig(6L, 3L, "TASK12_TNDS_XE_MAY", "Agency task 1 và 2 TNDS xe máy", "AGENCY", null, "TNDS_XE_MAY", null, null, "TASK_1_2", "AGENCY", new BigDecimal("0.02"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),
                new RateMatrixConfig(7L, 3L, "TASK12_TNDS_O_TO", "Agency task 1 và 2 TNDS ô tô", "AGENCY", null, "TNDS_O_TO", null, null, "TASK_1_2", "AGENCY", new BigDecimal("0.01"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),

                new RateMatrixConfig(8L, 5L, "TASK123_DONG_MIN", "Agency Đồng không đạt mốc", "AGENCY", "DONG", null, null, null, "TASK_1_2_3", "AGENCY", new BigDecimal("0.02"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),
                new RateMatrixConfig(9L, 5L, "TASK123_BAC_MIN", "Agency Bạc không đạt mốc", "AGENCY", "BAC", null, null, null, "TASK_1_2_3", "AGENCY", new BigDecimal("0.02"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01"),
                new RateMatrixConfig(10L, 6L, "TASK123_VANG_RATE", "Agency Vàng hưởng 1%", "AGENCY", "VANG", null, null, null, "TASK_1_2_3", "AGENCY", new BigDecimal("0.01"), "PERCENT", LocalDate.of(2025, 7, 1), null, 1, "ACTIVE", "2025-07-01", "2025-07-01")
        );
    }
}
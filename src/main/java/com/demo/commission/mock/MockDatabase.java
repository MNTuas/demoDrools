package com.demo.commission.mock;

import com.demo.commission.domain.*;
import com.demo.commission.domain.PolicyConfig;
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
                        "CORE_AGENCY_2026",
                        "Core Agency 2026",
                        "CORE",
                        "EXCLUSIVE",
                        "SALES_COMMISSION",
                        "Core policy handle nhiều sản phẩm bằng product group",
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2026, 12, 31),
                        10,
                        "ACTIVE",
                        "2026-01-01 00:00:00",
                        "2026-01-01 00:00:00"
                )
        );
    }

        public List<PolicyAssignmentConfig> policyAssignments() {
        return List.of(
                new PolicyAssignmentConfig(
                        1L,
                        1L,
                        "CHANNEL",
                        "=",
                        "AGENCY",
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2026, 12, 31),
                        "ACTIVE",
                        "2026-01-01 00:00:00",
                        "2026-01-01 00:00:00"
                )
        );
    }

    public List<FormulaConfig> formulas() {
        return List.of(
                new FormulaConfig(1L, "F_PRODUCT_COMMISSION", "Product Commission", "APE * RATE", "Hoa hồng sản phẩm", "ACTIVE", "2026-01-01", "2026-01-01"),
                new FormulaConfig(2L, "F_KPI_BONUS", "KPI Bonus", "BASE_COMMISSION * BONUS_RATE", "Thưởng KPI", "ACTIVE", "2026-01-01", "2026-01-01"),
                new FormulaConfig(3L, "F_TEAM_BONUS", "Team Bonus", "BASE_COMMISSION * TIER_RATE", "Thưởng team", "ACTIVE", "2026-01-01", "2026-01-01"),
                new FormulaConfig(4L, "F_F1_OVERRIDE", "F1 Override", "APE * F1_OVERRIDE_RATE", "Override F1", "ACTIVE", "2026-01-01", "2026-01-01"),
                new FormulaConfig(5L, "F_F2_OVERRIDE", "F2 Override", "APE * F2_OVERRIDE_RATE", "Override F2", "ACTIVE", "2026-01-01", "2026-01-01")
        );
    }

    public List<CommissionRuleConfig> rules() {
        return List.of(
                new CommissionRuleConfig(1L, 1L, "PRODUCT_COMMISSION", "Hoa hồng sản phẩm", "BASE", 1L, "SELLING_AGENT", 1, true, null, "CORE", null, 100, true, "ACTIVE", "2026-01-01", "2026-01-01"),
                new CommissionRuleConfig(2L, 1L, "KPI_BONUS", "Thưởng KPI", "BONUS", 2L, "SELLING_AGENT", 2, true, "PRODUCT_COMMISSION", "CORE", null, 90, true, "ACTIVE", "2026-01-01", "2026-01-01"),
                new CommissionRuleConfig(3L, 1L, "TEAM_BONUS", "Thưởng team", "BONUS", 3L, "SELLING_AGENT", 3, true, "PRODUCT_COMMISSION", "CORE", null, 80, true, "ACTIVE", "2026-01-01", "2026-01-01"),
                new CommissionRuleConfig(4L, 1L, "F1_OVERRIDE", "Override F1", "OVERRIDE", 4L, "F1", 4, true, null, "OVERRIDE", null, 70, true, "ACTIVE", "2026-01-01", "2026-01-01"),
                new CommissionRuleConfig(5L, 1L, "F2_OVERRIDE", "Override F2", "OVERRIDE", 5L, "F2", 5, true, null, "OVERRIDE", null, 60, true, "ACTIVE", "2026-01-01", "2026-01-01")
        );
    }

    public List<RuleConditionConfig> ruleConditions() {
        return List.of(
                new RuleConditionConfig(1L, 2L, "KPI", ">=", "80", "CONSTANT", null, 1, 1, null, "2026-01-01", "2026-01-01"),
                new RuleConditionConfig(2L, 3L, "TEAM_APE", ">=", "300000000", "CONSTANT", null, 1, 1, null, "2026-01-01", "2026-01-01"),
                new RuleConditionConfig(3L, 4L, "HAS_F1", "=", "true", "CONSTANT", null, 1, 1, null, "2026-01-01", "2026-01-01"),
                new RuleConditionConfig(4L, 5L, "HAS_F2", "=", "true", "CONSTANT", null, 1, 1, null, "2026-01-01", "2026-01-01")
        );
    }

    public List<VariableConfig> variables() {
        return List.of(
                new VariableConfig(1L, "APE", "Annual Premium Equivalent", "INPUT", "DECIMAL", "FIELD", "CONTRACT", "ape", "0", true, "APE hợp đồng", "2026-01-01", "2026-01-01"),
                new VariableConfig(2L, "PRODUCT_CODE", "Product Code", "INPUT", "STRING", "FIELD", "CONTRACT", "product_code", null, true, "Mã sản phẩm", "2026-01-01", "2026-01-01"),
                new VariableConfig(3L, "PRODUCT_GROUP", "Product Group", "INPUT", "STRING", "FIELD", "PRODUCT", "product_group", null, true, "Nhóm sản phẩm", "2026-01-01", "2026-01-01"),
                new VariableConfig(4L, "CHANNEL", "Channel", "INPUT", "STRING", "FIELD", "CONTRACT", "channel", null, true, "Kênh bán", "2026-01-01", "2026-01-01"),
                new VariableConfig(5L, "REGION", "Region", "INPUT", "STRING", "FIELD", "AGENT", "region", null, true, "Vùng", "2026-01-01", "2026-01-01"),
                new VariableConfig(6L, "REGION_GROUP", "Region Group", "INPUT", "STRING", "FIELD", "REGION", "region_group", null, true, "Nhóm vùng", "2026-01-01", "2026-01-01"),
                new VariableConfig(7L, "RANK", "Rank", "INPUT", "STRING", "FIELD", "AGENT", "rank", null, true, "Rank", "2026-01-01", "2026-01-01"),
                new VariableConfig(8L, "RANK_GROUP", "Rank Group", "INPUT", "STRING", "FIELD", "RANK", "rank_group", null, true, "Nhóm rank", "2026-01-01", "2026-01-01"),
                new VariableConfig(9L, "KPI", "KPI Score", "INPUT", "DECIMAL", "FIELD", "KPI", "score", "0", true, "KPI", "2026-01-01", "2026-01-01"),
                new VariableConfig(10L, "TEAM_APE", "Team APE", "INPUT", "DECIMAL", "FIELD", "TEAM", "ape", "0", true, "APE team", "2026-01-01", "2026-01-01"),
                new VariableConfig(11L, "HAS_F1", "Has F1", "INPUT", "BOOLEAN", "FIELD", "HIERARCHY", "has_f1", "false", true, "Có F1", "2026-01-01", "2026-01-01"),
                new VariableConfig(12L, "HAS_F2", "Has F2", "INPUT", "BOOLEAN", "FIELD", "HIERARCHY", "has_f2", "false", true, "Có F2", "2026-01-01", "2026-01-01"),
                new VariableConfig(13L, "BASE_COMMISSION", "Base Commission", "RUNTIME", "DECIMAL", "RUNTIME", "ENGINE", "base_commission", "0", false, "Hoa hồng base", "2026-01-01", "2026-01-01"),
                new VariableConfig(14L, "RATE", "Commission Rate", "DERIVED", "DECIMAL", "RATE_MATRIX", "COMMISSION_RATE_MATRIX", "rate_value", "0", false, "Rate matrix", "2026-01-01", "2026-01-01")
        );
    }

    public List<RuleParameterConfig> ruleParameters() {
        return List.of(
                new RuleParameterConfig(1L, 2L, "BONUS_RATE", "BONUS_RATE", "0.04", "DECIMAL", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), "ACTIVE", "2026-01-01", "2026-01-01"),
                new RuleParameterConfig(2L, 4L, "F1_OVERRIDE_RATE", "F1_OVERRIDE_RATE", "0.02", "DECIMAL", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), "ACTIVE", "2026-01-01", "2026-01-01"),
                new RuleParameterConfig(3L, 5L, "F2_OVERRIDE_RATE", "F2_OVERRIDE_RATE", "0.01", "DECIMAL", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), "ACTIVE", "2026-01-01", "2026-01-01")
        );
    }

    public List<TierConfig> tiers() {
        return List.of(
                new TierConfig(1L, 3L, "TEAM_APE", new BigDecimal("100000000"), new BigDecimal("299999999"), "PERCENT", new BigDecimal("0.02"), 3, "ACTIVE", "2026-01-01", "2026-01-01"),
                new TierConfig(2L, 3L, "TEAM_APE", new BigDecimal("300000000"), new BigDecimal("499999999"), "PERCENT", new BigDecimal("0.04"), 2, "ACTIVE", "2026-01-01", "2026-01-01"),
                new TierConfig(3L, 3L, "TEAM_APE", new BigDecimal("500000000"), null, "PERCENT", new BigDecimal("0.06"), 1, "ACTIVE", "2026-01-01", "2026-01-01")
        );
    }

    public List<RateMatrixConfig> rateMatrices() {
        return List.of(
                new RateMatrixConfig(1L, 1L, "RATE_LIFE_SENIOR_SOUTH", "LIFE + SENIOR + SOUTH", new BigDecimal("0.18"), "PERCENT", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), 10, "ACTIVE", "2026-01-01", "2026-01-01"),
                new RateMatrixConfig(2L, 1L, "RATE_LIFE_PREMIUM_GOLD_HCM_EXCEPTION", "Exception LIFE_PREMIUM GOLD HCM", new BigDecimal("0.20"), "PERCENT", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), 1, "ACTIVE", "2026-01-01", "2026-01-01"),
                new RateMatrixConfig(3L, 1L, "RATE_DEFAULT_AGENCY", "Default Agency", new BigDecimal("0.05"), "PERCENT", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), 999, "ACTIVE", "2026-01-01", "2026-01-01")
        );
    }

    public List<RateMatrixConditionConfig> rateMatrixConditions() {
        return List.of(
                new RateMatrixConditionConfig(1L, 1L, "PRODUCT_GROUP", "=", "LIFE", "CONSTANT", null, 1, "2026-01-01", "2026-01-01"),
                new RateMatrixConditionConfig(2L, 1L, "RANK_GROUP", "=", "SENIOR", "CONSTANT", null, 2, "2026-01-01", "2026-01-01"),
                new RateMatrixConditionConfig(3L, 1L, "REGION_GROUP", "=", "SOUTH", "CONSTANT", null, 3, "2026-01-01", "2026-01-01"),
                new RateMatrixConditionConfig(4L, 1L, "CHANNEL", "=", "AGENCY", "CONSTANT", null, 4, "2026-01-01", "2026-01-01"),

                new RateMatrixConditionConfig(5L, 2L, "PRODUCT_CODE", "=", "LIFE_PREMIUM", "CONSTANT", null, 1, "2026-01-01", "2026-01-01"),
                new RateMatrixConditionConfig(6L, 2L, "RANK", "=", "GOLD", "CONSTANT", null, 2, "2026-01-01", "2026-01-01"),
                new RateMatrixConditionConfig(7L, 2L, "REGION", "=", "HCM", "CONSTANT", null, 3, "2026-01-01", "2026-01-01"),
                new RateMatrixConditionConfig(8L, 2L, "CHANNEL", "=", "AGENCY", "CONSTANT", null, 4, "2026-01-01", "2026-01-01"),

                new RateMatrixConditionConfig(9L, 3L, "CHANNEL", "=", "AGENCY", "CONSTANT", null, 1, "2026-01-01", "2026-01-01")
        );
    }
}
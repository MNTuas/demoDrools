package com.demo.commission.domain;

public record CommissionRuleConfig(
        Long id,
        Long policyId,
        String ruleCode,
        String ruleName,
        String ruleType,
        Long formulaId,
        String receiverType,
        Integer priority,
        Boolean stackable,
        String dependsOnRuleCode,
        String agendaGroup,
        String activationGroup,
        Integer salience,
        Boolean noLoop,
        String executionMode,
        String status,
        String createdAt,
        String updatedAt
) {
}
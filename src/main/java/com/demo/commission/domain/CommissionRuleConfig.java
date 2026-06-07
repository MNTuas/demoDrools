package com.demo.commission.domain;

public class CommissionRuleConfig {

        private Long id;
        private Long policyId;
        private String ruleCode;
        private String ruleName;
        private String ruleType;
        private Long formulaId;
        private String receiverType;
        private Integer priority;
        private Boolean stackable;
        private String dependsOnRuleCode;
        private String agendaGroup;
        private String activationGroup;
        private Integer salience;
        private Boolean noLoop;
        private String status;
        private String createdAt;
        private String updatedAt;

        public CommissionRuleConfig() {
        }

        public CommissionRuleConfig(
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
                        String status,
                        String createdAt,
                        String updatedAt
        ) {
                this.id = id;
                this.policyId = policyId;
                this.ruleCode = ruleCode;
                this.ruleName = ruleName;
                this.ruleType = ruleType;
                this.formulaId = formulaId;
                this.receiverType = receiverType;
                this.priority = priority;
                this.stackable = stackable;
                this.dependsOnRuleCode = dependsOnRuleCode;
                this.agendaGroup = agendaGroup;
                this.activationGroup = activationGroup;
                this.salience = salience;
                this.noLoop = noLoop;
                this.status = status;
                this.createdAt = createdAt;
                this.updatedAt = updatedAt;
        }

        public Long id() {
                return id;
        }

        public Long policyId() {
                return policyId;
        }

        public String ruleCode() {
                return ruleCode;
        }

        public Long formulaId() {
                return formulaId;
        }

        public Integer priority() {
                return priority;
        }

        public String dependsOnRuleCode() {
                return dependsOnRuleCode;
        }

        public String status() {
                return status;
        }
}
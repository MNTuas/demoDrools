package com.demo.commission.domain;

public class FormulaConfig {

        private Long id;
        private String formulaCode;
        private String formulaName;
        private String expression;
        private String description;
        private String status;
        private String createdAt;
        private String updatedAt;

        public FormulaConfig() {
        }

        public FormulaConfig(
                        Long id,
                        String formulaCode,
                        String formulaName,
                        String expression,
                        String description,
                        String status,
                        String createdAt,
                        String updatedAt
        ) {
                this.id = id;
                this.formulaCode = formulaCode;
                this.formulaName = formulaName;
                this.expression = expression;
                this.description = description;
                this.status = status;
                this.createdAt = createdAt;
                this.updatedAt = updatedAt;
        }

        public Long id() {
                return id;
        }

        public String formulaCode() {
                return formulaCode;
        }

        public String expression() {
                return expression;
        }

        public String status() {
                return status;
        }
}
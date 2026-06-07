package com.demo.commission.service;

import com.demo.commission.domain.*;
import com.demo.commission.mock.MockDatabase;
import org.mvel2.MVEL;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class CommissionCalculationService {

    private final MockDatabase db;

    public CommissionCalculationService(MockDatabase db) {
        this.db = db;
    }

    public boolean canRun(CommissionRuleConfig rule, CommissionContext context) {
        if (!"ACTIVE".equals(rule.status())) {
            return false;
        }

        String contextMode = String.valueOf(context.get("EXECUTION_MODE"));

        if (rule.executionMode() != null
                && !"ALL".equals(rule.executionMode())
                && !rule.executionMode().equals(contextMode)) {
            return false;
        }

        if (rule.dependsOnRuleCode() != null
                && !context.getResults().containsKey(rule.dependsOnRuleCode())) {
            return false;
        }

        return conditionsPass(rule.id(), context);
    }

    public void execute(CommissionRuleConfig rule, CommissionContext context) {
        BigDecimal amount = calculate(rule, context);
        context.addResult(rule.ruleCode(), amount);
    }

    private boolean conditionsPass(Long ruleId, CommissionContext context) {
        List<RuleConditionConfig> conditions = db.ruleConditions().stream()
                .filter(c -> c.ruleId().equals(ruleId))
                .toList();

        for (RuleConditionConfig condition : conditions) {
            Object actual = context.get(condition.variableCode());

            if (!compare(actual, condition.operator(), condition.compareValue())) {
                return false;
            }
        }

        return true;
    }

    private boolean compare(Object actual, String operator, String expected) {
        if (actual == null) {
            return false;
        }

        return switch (operator) {
            case "=" -> actual.toString().equalsIgnoreCase(expected);

            case "IN" -> {
                String actualText = actual.toString();
                yield List.of(expected.split(",")).stream()
                        .map(String::trim)
                        .anyMatch(v -> v.equalsIgnoreCase(actualText));
            }

            case ">=" -> new BigDecimal(actual.toString()).compareTo(new BigDecimal(expected)) >= 0;
            case "<=" -> new BigDecimal(actual.toString()).compareTo(new BigDecimal(expected)) <= 0;
            case ">" -> new BigDecimal(actual.toString()).compareTo(new BigDecimal(expected)) > 0;
            case "<" -> new BigDecimal(actual.toString()).compareTo(new BigDecimal(expected)) < 0;

            default -> throw new IllegalArgumentException("Unsupported operator: " + operator);
        };
    }

    private BigDecimal calculate(CommissionRuleConfig rule, CommissionContext context) {
        Optional<FormulaConfig> formulaOpt = db.formulas().stream()
                .filter(f -> f.id().equals(rule.formulaId()))
                .filter(f -> "ACTIVE".equals(f.status()))
                .findFirst();

        if (formulaOpt.isEmpty()) {
            return BigDecimal.ZERO;
        }

        FormulaConfig formula = formulaOpt.get();
        String expression = formula.expression();
        Map<String, Object> evalVars = buildEvaluationVariables(rule, context, expression);

        Object result = MVEL.eval(expression, evalVars);
        if (result == null) {
            return BigDecimal.ZERO;
        }

        if (result instanceof BigDecimal decimal) {
            return decimal;
        }

        if (result instanceof Number number) {
            return new BigDecimal(number.toString());
        }

        return new BigDecimal(result.toString());
    }

    private Map<String, Object> buildEvaluationVariables(
            CommissionRuleConfig rule,
            CommissionContext context,
            String expression
    ) {
        Map<String, Object> evalVars = new HashMap<>(context.getVariables());

        // Load configured rule parameters from DB (BONUS_RATE, F1_OVERRIDE_RATE, ...)
        db.ruleParameters().stream()
                .filter(p -> p.ruleId().equals(rule.id()))
                .filter(p -> "ACTIVE".equals(p.status()))
                .forEach(p -> {
                    BigDecimal value = new BigDecimal(p.parameterValue());
                    evalVars.put(p.parameterCode(), value);
                    evalVars.put(p.variableCode(), value);
                    context.put(p.parameterCode(), value);
                    context.put(p.variableCode(), value);
                });

        // Load derived runtime variables from DB tables when formula references them
        Set<String> tokens = extractExpressionTokens(expression);
        if (tokens.contains("RATE")) {
            BigDecimal rate = resolveRate(rule.id(), context);
            evalVars.put("RATE", rate);
            context.put("RATE", rate);
        }

        if (tokens.contains("TIER_RATE")) {
            BigDecimal tierRate = resolveTierRate(rule.id(), context);
            evalVars.put("TIER_RATE", tierRate);
            context.put("TIER_RATE", tierRate);
        }

        if (tokens.contains("FIXED_AMOUNT")) {
            BigDecimal fixedAmount = resolveFixedAmount(rule.id(), context);
            evalVars.put("FIXED_AMOUNT", fixedAmount);
            context.put("FIXED_AMOUNT", fixedAmount);
        }

        return evalVars;
    }

    private BigDecimal resolveFixedAmount(Long ruleId, CommissionContext context) {
        BigDecimal value = context.getDecimal("MONTHLY_TOTAL_PREMIUM");

        return db.tiers().stream()
                .filter(t -> t.ruleId().equals(ruleId))
                .filter(t -> "ACTIVE".equals(t.status()))
                .filter(t -> value.compareTo(t.minValue()) >= 0)
                .filter(t -> t.maxValue() == null || value.compareTo(t.maxValue()) <= 0)
                .sorted(Comparator.comparing(TierConfig::priority))
                .findFirst()
                .map(TierConfig::bonusValue)
                .orElse(BigDecimal.ZERO);
    }

    private Set<String> extractExpressionTokens(String expression) {
        Pattern tokenPattern = Pattern.compile("\\b[A-Z_][A-Z0-9_]*\\b");
        Matcher matcher = tokenPattern.matcher(expression);
        Set<String> tokens = new java.util.HashSet<>();

        while (matcher.find()) {
            tokens.add(matcher.group());
        }

        return tokens;
    }

    private BigDecimal resolveParameter(Long ruleId, String parameterCode) {
        return db.ruleParameters().stream()
                .filter(p -> p.ruleId().equals(ruleId))
                .filter(p -> p.parameterCode().equals(parameterCode))
                .filter(p -> "ACTIVE".equals(p.status()))
                .findFirst()
                .map(p -> new BigDecimal(p.parameterValue()))
                .orElse(BigDecimal.ZERO);
    }

    private BigDecimal resolveTierRate(Long ruleId, CommissionContext context) {

        return db.tiers().stream()
                .filter(t -> t.ruleId().equals(ruleId))
                .filter(t -> "ACTIVE".equals(t.status()))
                .filter(t -> {

                    String variable = t.variableCode(); // lấy từ DB
                    BigDecimal value = context.getDecimal(variable);

                    return value.compareTo(t.minValue()) >= 0 &&
                            (t.maxValue() == null || value.compareTo(t.maxValue()) <= 0);
                })
                .sorted(Comparator.comparing(TierConfig::priority))
                .findFirst()
                .map(TierConfig::bonusValue)
                .orElse(BigDecimal.ZERO);
    }


    private BigDecimal resolveRate(Long ruleId, CommissionContext context) {
        return db.rateMatrices().stream()
                .filter(r -> r.ruleId().equals(ruleId))
                .filter(r -> "ACTIVE".equals(r.status()))
                .filter(r -> matchNullable(r.receiverType(), context.get("RECEIVER_TYPE")))
                .filter(r -> matchNullable(r.receiverRank(), context.get("RECEIVER_RANK")))
                .filter(r -> matchNullable(r.productCode(), context.get("PRODUCT_CODE")))
                .filter(r -> matchNullable(r.rankCode(), context.get("SELLER_RANK")))
                .filter(r -> matchNullable(r.regionCode(), context.get("REGION_CODE")))
                .filter(r -> matchNullable(r.taskCode(), context.get("TASK_CODE")))
                .filter(r -> matchNullable(r.channel(), context.get("CHANNEL")))
                .sorted(Comparator.comparing(RateMatrixConfig::priority))
                .findFirst()
                .map(RateMatrixConfig::rateValue)
                .orElse(BigDecimal.ZERO);
    }

    private boolean matchNullable(String configValue, Object actualValue) {
        if (configValue == null || "NULL".equalsIgnoreCase(configValue)) {
            return true;
        }

        if (actualValue == null) {
            return false;
        }

        return configValue.equalsIgnoreCase(actualValue.toString());
    }

//    private boolean rateConditionsPass(Long rateMatrixId, CommissionContext context) {
//        List<RateMatrixConditionConfig> conditions = db.rateMatrixConditions().stream()
//                .filter(c -> c.rateMatrixId().equals(rateMatrixId))
//                .toList();
//
//        for (RateMatrixConditionConfig condition : conditions) {
//            Object actual = context.get(condition.variableCode());
//
//            if (!compare(actual, condition.operator(), condition.compareValue())) {
//                return false;
//            }
//        }
//
//        return true;
//    }
}
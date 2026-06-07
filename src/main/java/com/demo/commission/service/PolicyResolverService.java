package com.demo.commission.service;

import com.demo.commission.domain.CommissionContext;
import com.demo.commission.domain.PolicyAssignmentConfig;
import com.demo.commission.domain.PolicyConfig;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
public class PolicyResolverService {

    public List<PolicyConfig> resolvePolicies(
            CommissionContext context,
            List<PolicyConfig> policies,
            List<PolicyAssignmentConfig> assignments
    ) {
        LocalDate today = LocalDate.of(2026, 8, 10);

        return policies.stream()
                .filter(p -> "ACTIVE".equals(p.status()))
                .filter(p -> !today.isBefore(p.startDate()) && !today.isAfter(p.endDate()))
                .filter(p -> matchAllAssignments(p.id(), context, assignments))
                .sorted(Comparator.comparing(PolicyConfig::priority))
                .toList();
    }

    private boolean matchAllAssignments(
            Long policyId,
            CommissionContext context,
            List<PolicyAssignmentConfig> assignments
    ) {
        List<PolicyAssignmentConfig> policyAssignments = assignments.stream()
                .filter(a -> a.policyId().equals(policyId))
                .filter(a -> "ACTIVE".equals(a.status()))
                .toList();

        for (PolicyAssignmentConfig assignment : policyAssignments) {
            Object actualValue = context.get(assignment.assignmentType());

            if (actualValue == null) {
                return false;
            }

            if ("=".equals(assignment.assignmentOperator())) {
                if (!actualValue.toString().equalsIgnoreCase(assignment.assignmentValue())) {
                    return false;
                }
            }

            if ("IN".equals(assignment.assignmentOperator())) {
                boolean matched = List.of(assignment.assignmentValue().split(",")).stream()
                        .map(String::trim)
                        .anyMatch(v -> v.equalsIgnoreCase(actualValue.toString()));

                if (!matched) {
                    return false;
                }
            }
        }

        return true;
    }
}
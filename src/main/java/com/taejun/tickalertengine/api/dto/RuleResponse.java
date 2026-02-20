package com.taejun.tickalertengine.api.dto;

import com.taejun.tickalertengine.domain.alert.AlertRule;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Builder
public class RuleResponse {
    private Long id;
    private Long userId;
    private String symbol;
    private String ruleType;
    private BigDecimal threshold;
    private Integer cooldownSeconds;
    private Boolean active;
    private OffsetDateTime createdAt;

    public static RuleResponse from(AlertRule rule) {
        return RuleResponse.builder()
                .id(rule.getId())
                .userId(rule.getUser().getId())
                .symbol(rule.getSymbol())
                .ruleType(rule.getRuleType().name())
                .threshold(rule.getThreshold())
                .cooldownSeconds(rule.getCooldownSeconds())
                .active(rule.getActive())
                .createdAt(rule.getCreatedAt())
                .build();
    }
}

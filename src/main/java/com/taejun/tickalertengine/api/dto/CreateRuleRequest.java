package com.taejun.tickalertengine.api.dto;

import com.taejun.tickalertengine.domain.rule.RuleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
public class CreateRuleRequest {

    @NotBlank
    private String symbol;

    @NotNull
    private RuleType ruleType;

    @NotNull
    private BigDecimal threshold;

    @Positive
    private Integer cooldownSeconds; // null 이면 기본 300

}

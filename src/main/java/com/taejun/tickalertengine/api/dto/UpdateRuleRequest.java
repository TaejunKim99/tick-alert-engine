package com.taejun.tickalertengine.api.dto;

import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
public class UpdateRuleRequest {
    private BigDecimal threshold;
    private Boolean active;

    @Positive
    private Integer cooldownSeconds;
}

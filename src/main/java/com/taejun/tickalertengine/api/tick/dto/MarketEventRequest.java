package com.taejun.tickalertengine.api.tick.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@NoArgsConstructor
public class MarketEventRequest {

    @NotBlank
    private String symbol;

    @NotNull
    private BigDecimal price;

    @NotNull
    private BigDecimal changeRate; // 단위 : 3.0 = 3%

    @NotNull
    private Long volume;

    // 없으면 서버에서 now()로 채움
    private OffsetDateTime ts;
}

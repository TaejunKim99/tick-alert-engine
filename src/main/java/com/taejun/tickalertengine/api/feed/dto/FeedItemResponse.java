package com.taejun.tickalertengine.api.feed.dto;

import com.taejun.tickalertengine.domain.alert.Alert;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Builder
public class FeedItemResponse {
    private Long id;
    private Long userId;
    private Long ruleId;
    private String symbol;
    private BigDecimal triggeredValue;
    private String message;
    private String status;
    private OffsetDateTime createdAt;

    public static FeedItemResponse from(Alert a) {
        return FeedItemResponse.builder()
                .id(a.getId())
                .userId(a.getUser().getId())
                .ruleId(a.getRule().getId())
                .symbol(a.getSymbol())
                .triggeredValue(a.getTriggeredValue())
                .message(a.getMessage())
                .status(a.getStatus().name())
                .createdAt(a.getCreatedAt())
                .build();
    }
}

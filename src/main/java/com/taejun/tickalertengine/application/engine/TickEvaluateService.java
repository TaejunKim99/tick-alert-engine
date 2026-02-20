package com.taejun.tickalertengine.application.engine;

import com.taejun.tickalertengine.domain.alert.Alert;
import com.taejun.tickalertengine.domain.alert.AlertRule;
import com.taejun.tickalertengine.domain.alert.AlertStatus;
import com.taejun.tickalertengine.domain.rule.RuleType;
import com.taejun.tickalertengine.infra.persistence.alert.AlertRepository;
import com.taejun.tickalertengine.infra.persistence.rule.AlertRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TickEvaluateService {

    private final AlertRuleRepository alertRuleRepository;
    private final AlertRepository alertRepository;

    @Transactional
    public int evaluate(String symbol, BigDecimal price, BigDecimal changeRate, Long volume, OffsetDateTime ts) {
        List<AlertRule> rules = alertRuleRepository.findBySymbolAndActiveTrue(symbol);
        if (rules.isEmpty()) {return 0;}

        int triggered = 0;

        for (AlertRule rule : rules) {
            if (!matches(rule, price, changeRate, volume)) continue;

            BigDecimal triggeredValue = selectTriggeredValue(rule.getRuleType(), price, changeRate, volume);

            String message = buildMessage(rule, triggeredValue, ts);

            Alert alert = new Alert(
                    rule.getUser(),
                    rule,
                    symbol,
                    triggeredValue,
                    message,
                    AlertStatus.SENT // 지금은 "발송"전 단계라도 피드로는 SENT로 두고 Step C에서 Slack 결과로 바꿔도 됨
            );

            alertRepository.save(alert);
            triggered++;
        }

        return triggered;
    }

    private boolean matches(AlertRule rule, BigDecimal price, BigDecimal changeRate, Long volume) {
        BigDecimal threshold = rule.getThreshold();
        RuleType type = rule.getRuleType();

        return switch (type) {
            case PRICE_ABOVE -> price.compareTo(threshold) > 0;
            case PRICE_BELOW -> price.compareTo(threshold) < 0;
            case CHANGE_RATE_ABOVE -> changeRate.compareTo(threshold) > 0; // 3.0 = 3%
            case VOLUME_ABOVE -> BigDecimal.valueOf(volume).compareTo(threshold) > 0;
        };
    }

    private BigDecimal selectTriggeredValue(RuleType type, BigDecimal price, BigDecimal changeRate, Long volume) {
        return switch (type) {
            case PRICE_ABOVE, PRICE_BELOW -> price;
            case CHANGE_RATE_ABOVE -> changeRate;
            case VOLUME_ABOVE -> BigDecimal.valueOf(volume);
        };
    }

    private String buildMessage(AlertRule rule, BigDecimal triggeredValue, OffsetDateTime ts) {
        return "[tick-alert-engine] rule matched"
                + " | userId=" + rule.getUser().getId()
                + " | ruleId=" + rule.getId()
                + " | symbol=" + rule.getSymbol()
                + " | type=" + rule.getRuleType()
                + " | threshold=" + rule.getThreshold()
                + " | value=" + triggeredValue
                + " | ts=" + ts;
    }
}

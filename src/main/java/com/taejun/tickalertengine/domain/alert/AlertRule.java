package com.taejun.tickalertengine.domain.alert;

import com.taejun.tickalertengine.domain.common.BaseEntity;
import com.taejun.tickalertengine.domain.rule.RuleType;
import com.taejun.tickalertengine.domain.user.User;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "alert_rules", indexes = {
        @Index(name = "idx_alert_rules_user_active", columnList = "user_id,is_active")
})
public class AlertRule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //FK
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 32)
    private String symbol;

    @Enumerated(EnumType.STRING)
    @Column(name = "rule_type", nullable = false, length = 32)
    private RuleType ruleType;

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal threshold;

    @Column(name = "cooldown_seconds", nullable = false)
    private Integer cooldownSeconds = 300;

    @Column(name = "is_active", nullable = false)
    private Boolean active = true;

    protected AlertRule() {}

    public AlertRule(User user, String symbol, RuleType ruleType, BigDecimal threshold, Integer cooldownSeconds) {
        this.user = user;
        this.symbol = symbol;
        this.ruleType = ruleType;
        this.threshold = threshold;
        this.cooldownSeconds = (cooldownSeconds == null ? 300 : cooldownSeconds);
        this.active = true;
    }


    public void deactivate() { this.active = false; }
    public void activate() { this.active = true; }

    public void updateThreshold(BigDecimal threshold) {
        this.threshold = threshold;
    }

    public void updateCooldownSeconds(Integer cooldownSeconds) {
        if (cooldownSeconds != null) this.cooldownSeconds = cooldownSeconds;
    }

}

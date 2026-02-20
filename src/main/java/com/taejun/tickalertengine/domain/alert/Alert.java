package com.taejun.tickalertengine.domain.alert;

import com.taejun.tickalertengine.domain.common.BaseEntity;
import com.taejun.tickalertengine.domain.user.User;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "alerts",
        indexes = {
                @Index(name = "idx_alerts_user_created_at", columnList = "user_id,created_at"),
                @Index(name = "idx_alerts_rule_created_at", columnList = "rule_id,created_at")
        })
public class Alert extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // FK (피드 조회 성능 위해 user_id 유지)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rule_id", nullable = false)
    private AlertRule rule;

    @Column(nullable = false, length = 32)
    private String symbol;

    @Column(name = "triggered_value", nullable = false, precision = 18, scale = 6)
    private BigDecimal triggeredValue;

    @Column(nullable = false, columnDefinition = "text")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private AlertStatus status = AlertStatus.SENT;

    protected Alert() {}

    public Alert(User user, AlertRule rule, String symbol, BigDecimal triggeredValue, String message, AlertStatus status) {
        this.user = user;
        this.rule = rule;
        this.symbol = symbol;
        this.triggeredValue = triggeredValue;
        this.message = message;
        this.status = (status == null ? AlertStatus.SENT : status);
    }


    public void markFailed() { this.status = AlertStatus.FAILED; }
}
package com.taejun.tickalertengine.infra.persistence.rule;

import com.taejun.tickalertengine.domain.alert.AlertRule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlertRuleRepository extends JpaRepository<AlertRule, Long> {
    List<AlertRule> findByUserId(Long userId);
    List<AlertRule> findByUserIdAndActiveTrue(Long userId);
    List<AlertRule> findBySymbolAndActiveTrue(String symbol);
}

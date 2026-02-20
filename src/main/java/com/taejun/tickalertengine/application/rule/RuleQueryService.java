package com.taejun.tickalertengine.application.rule;

import com.taejun.tickalertengine.api.dto.RuleResponse;
import com.taejun.tickalertengine.domain.alert.AlertRule;
import com.taejun.tickalertengine.infra.persistence.rule.AlertRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RuleQueryService {

    private final AlertRuleRepository alertRuleRepository;

    @Transactional(readOnly = true)
    public List<RuleResponse> list(Long userId, boolean activeOnly) {
        var rules = activeOnly
                ? alertRuleRepository.findByUserIdAndActiveTrue(userId)
                : alertRuleRepository.findByUserId(userId);

        return rules.stream().map(RuleResponse::from).toList();
    }
}

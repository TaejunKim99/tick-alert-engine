package com.taejun.tickalertengine.application.rule;

import com.taejun.tickalertengine.api.dto.CreateRuleRequest;
import com.taejun.tickalertengine.api.dto.RuleResponse;
import com.taejun.tickalertengine.api.dto.UpdateRuleRequest;
import com.taejun.tickalertengine.domain.alert.AlertRule;
import com.taejun.tickalertengine.domain.user.User;
import com.taejun.tickalertengine.infra.persistence.rule.AlertRuleRepository;
import com.taejun.tickalertengine.infra.persistence.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class RuleCommandService {

    private final UserRepository userRepository;
    private final AlertRuleRepository alertRuleRepository;

    @Transactional
    public RuleResponse create(Long userId, CreateRuleRequest req) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "user not found" + userId));

        AlertRule rule = new AlertRule(
                user,
                req.getSymbol(),
                req.getRuleType(),
                req.getThreshold(),
                req.getCooldownSeconds()
        );

        AlertRule saved = alertRuleRepository.save(rule);
        return RuleResponse.from(saved);
    }

    @Transactional
    public RuleResponse update(Long userId, Long ruleId, UpdateRuleRequest req) {
        AlertRule rule = alertRuleRepository.findById(ruleId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "rule not found: " + ruleId));

        // 간단한 소유권 체크 (MVP지만 최소 안전장치)
        if (!rule.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(FORBIDDEN, "rule does not belong to user");
        }

        if (req.getThreshold() != null) {
            rule.updateThreshold(req.getThreshold());
        }

        if (req.getCooldownSeconds() != null) {
            rule.updateCooldownSeconds(req.getCooldownSeconds());
        }

        if (req.getActive() != null) {
            if (req.getActive()) {
                rule.activate();
            } else {
                rule.deactivate();
            }
        }

        return RuleResponse.from(rule);
    }

    @Transactional
    public void delete(Long userId, Long ruleId) {
        AlertRule rule = alertRuleRepository.findById(ruleId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "rule not found: " + ruleId));

        if (!rule.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(FORBIDDEN, "rule does not belong to user");
        }

        alertRuleRepository.delete(rule);
    }
}

package com.taejun.tickalertengine.api.rule;

import com.taejun.tickalertengine.api.dto.CreateRuleRequest;
import com.taejun.tickalertengine.api.dto.RuleResponse;
import com.taejun.tickalertengine.api.dto.UpdateRuleRequest;
import com.taejun.tickalertengine.application.rule.RuleCommandService;
import com.taejun.tickalertengine.application.rule.RuleQueryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rules")
public class RuleController {

    private final RuleCommandService ruleCommandService;
    private final RuleQueryService ruleQueryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RuleResponse create(@RequestParam Long userId, @Valid @RequestBody CreateRuleRequest request) {
        return ruleCommandService.create(userId, request);
    }

    @GetMapping
    public List<RuleResponse> list(@RequestParam Long userId,
                                   @RequestParam(defaultValue = "false") boolean activeOnly) {
        return ruleQueryService.list(userId, activeOnly);
    }

    @PatchMapping("/{ruleId}")
    public RuleResponse update(@RequestParam Long userId, @PathVariable Long ruleId,
                               @Valid @RequestBody UpdateRuleRequest request) {
        return ruleCommandService.update(userId, ruleId, request);
    }

    @DeleteMapping("/{ruleId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@RequestParam Long userId, @PathVariable Long ruleId) {
        ruleCommandService.delete(userId, ruleId);
    }
}

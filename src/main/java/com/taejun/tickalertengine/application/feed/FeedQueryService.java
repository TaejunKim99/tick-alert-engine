package com.taejun.tickalertengine.application.feed;

import com.taejun.tickalertengine.api.feed.dto.FeedItemResponse;
import com.taejun.tickalertengine.infra.persistence.alert.AlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedQueryService {

    private final AlertRepository alertRepository;

    @Transactional(readOnly = true)
    public List<FeedItemResponse> list(Long userId, int limit) {
        int size = Math.min(Math.max(limit, 1), 100);
        var pageable = PageRequest.of(0, size);
        return alertRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable)
                .stream()
                .map(FeedItemResponse::from)
                .toList();
    }
}

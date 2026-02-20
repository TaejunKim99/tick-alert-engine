package com.taejun.tickalertengine.api.feed;

import com.taejun.tickalertengine.api.feed.dto.FeedItemResponse;
import com.taejun.tickalertengine.application.feed.FeedQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/feeds")
public class FeedController {

    private final FeedQueryService feedQueryService;

    @GetMapping
    public List<FeedItemResponse> list (@RequestParam Long userId, @RequestParam(defaultValue = "20") int limit) {
        return feedQueryService.list(userId, limit);
    }
}

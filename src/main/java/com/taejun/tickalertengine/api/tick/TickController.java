package com.taejun.tickalertengine.api.tick;

import com.taejun.tickalertengine.api.tick.dto.MarketEventRequest;
import com.taejun.tickalertengine.application.engine.TickEvaluateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ticks")
public class TickController {

    private final TickEvaluateService tickEvaluateService;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void ingest(@Valid @RequestBody MarketEventRequest req) {
        OffsetDateTime ts = (req.getTs() != null) ? req.getTs() : OffsetDateTime.now();
        tickEvaluateService.evaluate(req.getSymbol(), req.getPrice(), req.getChangeRate(), req.getVolume(), ts);
    }

}

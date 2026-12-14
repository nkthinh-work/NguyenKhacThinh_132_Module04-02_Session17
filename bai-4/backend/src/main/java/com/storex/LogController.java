package com.storex;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class LogController {
    private static final Logger log = LoggerFactory.getLogger(LogController.class);
    @Value("${spring.application.name}") private String appName;

    @GetMapping("/hello")
    public Map<String, String> hello() {
        String id = UUID.randomUUID().toString();
        log.info("StoreX request accepted eventId={}", id);
        return Map.of("service", appName, "eventId", id);
    }

    @GetMapping("/error")
    public Map<String, String> error() {
        String id = UUID.randomUUID().toString();
        try {
            throw new IllegalStateException("Simulated StoreX failure");
        } catch (IllegalStateException ex) {
            log.error("StoreX test error eventId=" + id, ex);
        }
        return Map.of("service", appName, "eventId", id);
    }

    // Bounded demo endpoint for local load testing.
    @PostMapping("/burst")
    public Map<String, Object> burst(@RequestParam(defaultValue = "1000") int count) {
        int n = Math.max(1, Math.min(count, 10000));
        String id = UUID.randomUUID().toString();
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) log.info("Burst eventId={} sequence={}", id, i);
        return Map.of("eventId", id, "attempted", n,
                      "elapsedMs", (System.nanoTime() - start) / 1_000_000);
    }
}

package com.airfranceklm.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class LoyaltyService {
    public Map<String, Object> execute(String action) {
        log.info("LoyaltyService action={}", action);
        return Map.of("module", "loyalty", "action", action, "status", "ok");
    }
}

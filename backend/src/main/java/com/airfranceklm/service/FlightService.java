package com.airfranceklm.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class FlightService {
    public Map<String, Object> execute(String action) {
        log.info("FlightService action={}", action);
        return Map.of("module", "flight", "action", action, "status", "ok");
    }
}

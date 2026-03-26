package com.airfranceklm.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class AirportService {
    public Map<String, Object> execute(String action) {
        log.info("AirportService action={}", action);
        return Map.of("module", "airport", "action", action, "status", "ok");
    }
}

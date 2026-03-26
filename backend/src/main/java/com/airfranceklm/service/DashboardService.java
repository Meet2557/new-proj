package com.airfranceklm.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class DashboardService {
    public Map<String, Object> execute(String action) {
        log.info("DashboardService action={}", action);
        return Map.of("module", "dashboard", "action", action, "status", "ok");
    }
}

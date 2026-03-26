package com.airfranceklm.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class CrewService {
    public Map<String, Object> execute(String action) {
        log.info("CrewService action={}", action);
        return Map.of("module", "crew", "action", action, "status", "ok");
    }
}

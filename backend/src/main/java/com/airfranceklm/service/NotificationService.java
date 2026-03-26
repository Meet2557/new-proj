package com.airfranceklm.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class NotificationService {
    public Map<String, Object> execute(String action) {
        log.info("NotificationService action={}", action);
        return Map.of("module", "notification", "action", action, "status", "ok");
    }
}

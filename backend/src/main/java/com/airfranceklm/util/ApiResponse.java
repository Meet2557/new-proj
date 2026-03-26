package com.airfranceklm.util;

import java.time.LocalDateTime;
import java.util.List;

public record ApiResponse<T>(boolean success, T data, String message, LocalDateTime timestamp, List<String> errors) {
    public static <T> ApiResponse<T> ok(T data, String message) {
        return new ApiResponse<>(true, data, message, LocalDateTime.now(), List.of());
    }
}

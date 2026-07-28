package com.waterx.safety.common;

import java.time.Instant;
import java.util.Map;

public record ApiError(String code, String message, Map<String, String> fieldErrors, Instant timestamp) {
    public static ApiError of(String code, String message) {
        return new ApiError(code, message, null, Instant.now());
    }
}


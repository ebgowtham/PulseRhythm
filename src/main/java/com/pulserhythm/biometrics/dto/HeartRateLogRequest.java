package com.pulserhythm.biometrics.dto;

public record HeartRateLogRequest(
    String deviceId,
    int bpm
) {
    public HeartRateLogRequest {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            throw new IllegalArgumentException("Device ID must not be null or empty");
        }
        if (bpm <= 0) {
            throw new IllegalArgumentException("BPM must be greater than 0");
        }
    }
}

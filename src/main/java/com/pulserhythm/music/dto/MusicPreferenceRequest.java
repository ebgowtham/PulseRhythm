package com.pulserhythm.music.dto;

import com.pulserhythm.music.model.SourceType;

public record MusicPreferenceRequest(
    String deviceId,
    String emotionState,
    SourceType sourceType,
    String sourceUri
) {
    public MusicPreferenceRequest {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            throw new IllegalArgumentException("Device ID must not be null or empty");
        }
        if (emotionState == null || emotionState.trim().isEmpty()) {
            throw new IllegalArgumentException("Emotion state must not be null or empty");
        }
        if (sourceType == null) {
            throw new IllegalArgumentException("Source type must not be null");
        }
        if (sourceUri == null || sourceUri.trim().isEmpty()) {
            throw new IllegalArgumentException("Source URI must not be null or empty");
        }
    }
}

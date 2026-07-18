package com.pulserhythm.music.dto;

import com.pulserhythm.music.model.SourceType;

public record MusicRecommendationResponse(
    String deviceId,
    String detectedEmotion,
    SourceType sourceType,
    String sourceUri
) {}

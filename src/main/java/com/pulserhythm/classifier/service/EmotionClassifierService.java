package com.pulserhythm.classifier.service;

import com.pulserhythm.classifier.model.EmotionState;

public interface EmotionClassifierService {
    EmotionState classifyEmotion(String deviceId);
}

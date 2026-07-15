package com.pulserhythm.biometrics.service;

import com.pulserhythm.biometrics.dto.HeartRateLogRequest;
import com.pulserhythm.biometrics.entity.HeartRateLog;

public interface BiometricsService {
    HeartRateLog logHeartRate(HeartRateLogRequest request);
}

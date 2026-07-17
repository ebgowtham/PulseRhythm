package com.pulserhythm.classifier.service;

import com.pulserhythm.biometrics.entity.HeartRateLog;
import com.pulserhythm.biometrics.repository.HeartRateLogRepository;
import com.pulserhythm.classifier.model.EmotionState;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmotionClassifierServiceImpl implements EmotionClassifierService {

    private final HeartRateLogRepository heartRateLogRepository;
    private static final double DEFAULT_BASELINE_BPM = 75.0;

    @Override
    @Transactional(readOnly = true)
    public EmotionState classifyEmotion(String deviceId) {
        LocalDateTime windowStart = LocalDateTime.now().minusSeconds(60);
        List<HeartRateLog> logs = heartRateLogRepository.findByDeviceIdAndRecordedAtAfter(deviceId, windowStart);

        double averageBpm;
        if (logs.isEmpty()) {
            log.info("No heart rate logs found in the last 60 seconds for deviceId: {}. Falling back to baseline: {} BPM", 
                    deviceId, DEFAULT_BASELINE_BPM);
            averageBpm = DEFAULT_BASELINE_BPM;
        } else {
            averageBpm = logs.stream()
                    .mapToInt(HeartRateLog::getBpm)
                    .average()
                    .orElse(DEFAULT_BASELINE_BPM);
            log.info("Calculated average BPM for deviceId: {} over {} logs: {}", deviceId, logs.size(), averageBpm);
        }

        if (averageBpm > 90) {
            return EmotionState.EXCITED_OR_STRESSED;
        } else if (averageBpm < 60) {
            return EmotionState.TIRED_OR_FATIGUED;
        } else {
            return EmotionState.CALM_OR_NORMAL;
        }
    }
}

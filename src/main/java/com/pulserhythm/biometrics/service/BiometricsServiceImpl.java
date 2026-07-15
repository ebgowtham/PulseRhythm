package com.pulserhythm.biometrics.service;

import com.pulserhythm.biometrics.dto.HeartRateLogRequest;
import com.pulserhythm.biometrics.entity.HeartRateLog;
import com.pulserhythm.biometrics.repository.HeartRateLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BiometricsServiceImpl implements BiometricsService {

    private final HeartRateLogRepository repository;

    @Override
    @Transactional
    public HeartRateLog logHeartRate(HeartRateLogRequest request) {
        HeartRateLog log = HeartRateLog.builder()
                .deviceId(request.deviceId())
                .bpm(request.bpm())
                .recordedAt(LocalDateTime.now())
                .build();
        return repository.save(log);
    }
}

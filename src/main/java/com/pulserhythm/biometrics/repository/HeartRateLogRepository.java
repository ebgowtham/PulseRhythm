package com.pulserhythm.biometrics.repository;

import com.pulserhythm.biometrics.entity.HeartRateLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HeartRateLogRepository extends JpaRepository<HeartRateLog, Long> {

    List<HeartRateLog> findByDeviceIdAndRecordedAtAfter(String deviceId, LocalDateTime recordedAt);
}

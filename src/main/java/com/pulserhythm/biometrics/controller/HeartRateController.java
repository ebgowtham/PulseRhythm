package com.pulserhythm.biometrics.controller;

import com.pulserhythm.biometrics.dto.HeartRateLogRequest;
import com.pulserhythm.biometrics.entity.HeartRateLog;
import com.pulserhythm.biometrics.service.BiometricsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/biometrics")
@RequiredArgsConstructor
public class HeartRateController {

    private final BiometricsService service;

    @PostMapping("/log")
    public ResponseEntity<HeartRateLog> logHeartRate(@RequestBody HeartRateLogRequest request) {
        HeartRateLog logged = service.logHeartRate(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(logged);
    }
}

package com.pulserhythm.music.service;

import com.pulserhythm.classifier.model.EmotionState;
import com.pulserhythm.classifier.service.EmotionClassifierService;
import com.pulserhythm.common.exception.ResourceNotFoundException;
import com.pulserhythm.music.dto.MusicPreferenceRequest;
import com.pulserhythm.music.dto.MusicRecommendationResponse;
import com.pulserhythm.music.entity.UserTrack;
import com.pulserhythm.music.repository.UserTrackRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class MusicServiceImpl implements MusicService {

    private final UserTrackRepository userTrackRepository;
    private final EmotionClassifierService emotionClassifierService;
    private final Random random = new Random();

    @Override
    @Transactional
    public UserTrack savePreference(MusicPreferenceRequest request) {
        // Validate emotionState represents a valid EmotionState enum value
        String emotionStateStr = request.emotionState().toUpperCase();
        try {
            EmotionState.valueOf(emotionStateStr);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid emotionState: '" + request.emotionState() + 
                    "'. Must be one of: EXCITED_OR_STRESSED, TIRED_OR_FATIGUED, CALM_OR_NORMAL");
        }

        UserTrack track = UserTrack.builder()
                .deviceId(request.deviceId())
                .emotionState(emotionStateStr)
                .sourceType(request.sourceType())
                .sourceUri(request.sourceUri())
                .build();

        log.info("Saving track preference for deviceId: {}, emotionState: {}, sourceType: {}", 
                track.getDeviceId(), track.getEmotionState(), track.getSourceType());
        return userTrackRepository.save(track);
    }

    @Override
    @Transactional(readOnly = true)
    public MusicRecommendationResponse recommendMusic(String deviceId) {
        // Classify the current emotion from heart rates
        EmotionState detectedEmotion = emotionClassifierService.classifyEmotion(deviceId);
        log.info("Detected emotion for recommendation for deviceId: {} is {}", deviceId, detectedEmotion);

        // Fetch tracks matching deviceId and detectedEmotion
        List<UserTrack> matchingTracks = userTrackRepository.findByDeviceIdAndEmotionState(deviceId, detectedEmotion.name());

        if (matchingTracks.isEmpty()) {
            throw new ResourceNotFoundException("No tracks configured for device ID '" + deviceId + 
                    "' matching detected emotion '" + detectedEmotion + "'. Please add a preference first.");
        }

        // Return a random track matching the condition
        UserTrack selectedTrack = matchingTracks.get(random.nextInt(matchingTracks.size()));
        log.info("Recommending track ID: {} of source type: {} for deviceId: {}", 
                selectedTrack.getId(), selectedTrack.getSourceType(), deviceId);

        return new MusicRecommendationResponse(
                deviceId,
                detectedEmotion.name(),
                selectedTrack.getSourceType(),
                selectedTrack.getSourceUri()
        );
    }
}

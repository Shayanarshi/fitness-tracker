package com.shayan.fitness.service;

import com.shayan.fitness.dto.RecommendationRequest;
import com.shayan.fitness.model.Activity;
import com.shayan.fitness.model.Recommendation;
import com.shayan.fitness.model.User;
import com.shayan.fitness.repository.ActivityRepository;
import com.shayan.fitness.repository.RecommendationRepository;
import com.shayan.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    private final RecommendationRepository recommendationRepository;
    public Recommendation generateRecommendation(RecommendationRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(()->new RuntimeException("User not Found " + request.getUserId()));


        Activity activity = activityRepository.findById(request.getActivityId())
                .orElseThrow(()->new RuntimeException("Activity not Found " + request.getActivityId()));


        Recommendation recommendation = Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvements(request.getImprovements())
                .suggestions(request.getSuggestions())
                .safety(request.getSafety())
                .build();


        return recommendationRepository.save(recommendation);
    }

    public List<Recommendation> getUserRecommendation(String userId) {
        return  recommendationRepository.findByUserId(userId);
    }

    public List<Recommendation> getActivityRecommendation(String activityId) {
        return  recommendationRepository.findByActivityId(activityId);

    }
}

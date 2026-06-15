package com.gauresh.cardadvisor.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gauresh.cardadvisor.dto.CardRecommendation;
import com.gauresh.cardadvisor.dto.RecommendationRequest;
import com.gauresh.cardadvisor.service.RecommendationService;

@RestController
@RequestMapping("/recommend")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(
            RecommendationService recommendationService) {

        this.recommendationService = recommendationService;
    }

    @PostMapping
    public List<CardRecommendation> recommend(
            @RequestBody RecommendationRequest request) {

        return recommendationService.evaluateCards(request);
    }
}
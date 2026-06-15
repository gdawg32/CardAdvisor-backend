package com.gauresh.cardadvisor.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gauresh.cardadvisor.dto.CardRecommendation;
import com.gauresh.cardadvisor.dto.RecommendationRequest;
import com.gauresh.cardadvisor.entity.CreditCard;
import com.gauresh.cardadvisor.entity.RewardCategory;
import com.gauresh.cardadvisor.repository.CreditCardRepository;

@Service
public class RecommendationService {

    private static final double LOUNGE_VALUE_PER_VISIT = 800.0;

    private final CreditCardRepository creditCardRepository;

    public RecommendationService(
            CreditCardRepository creditCardRepository) {

        this.creditCardRepository = creditCardRepository;
    }

    public List<CardRecommendation> evaluateCards(
            RecommendationRequest request) {

        List<CardRecommendation> results = new ArrayList<>();

        List<CreditCard> cards = creditCardRepository.findAll();

        for (CreditCard card : cards) {

            if (request.getAnnualIncome()
                    < card.getMinIncomeRequired()) {
                continue;
            }

            double totalRewards = 0.0;

            for (RewardCategory rule : card.getRewardCategories()) {

                double spend = getSpendForCategory(
                        request,
                        rule.getCategory());

                totalRewards += calculateReward(
                        spend,
                        rule);
            }

            totalRewards *= 12;

            double loungeValue =
                    card.getLoungeVisitsPerYear()
                            * LOUNGE_VALUE_PER_VISIT;

            double monthlyForeign =
                safe(request.getMonthlyForeign());

        if (
                monthlyForeign > 0
                &&
                !Boolean.TRUE.equals(card.getSupportsForex())
        ) {
        continue;
        }

        double forexCost = 0.0;

        if (Boolean.TRUE.equals(card.getSupportsForex())) {

        forexCost =
                monthlyForeign
                        * 12
                        * (card.getForexMarkupPercent() / 100);
        }

            double annualSpend =
                    calculateAnnualSpend(request);

            double fee = card.getAnnualFee();

            if (card.getFeeWaiverSpend() != null
                    && annualSpend >= card.getFeeWaiverSpend()) {

                fee = 0;
            }

            double netValue =
                    totalRewards
                            + loungeValue
                            - fee
                            - forexCost;
            
            String explanation =
            buildExplanation(
                    card,
                    totalRewards,
                    loungeValue,
                    fee);

            CardRecommendation recommendation =
                    new CardRecommendation();

            recommendation.setCardName(card.getName());
            recommendation.setIssuer(card.getIssuer());

            recommendation.setTotalRewards(round(totalRewards));
            recommendation.setLoungeValue(round(loungeValue));
            recommendation.setForexCost(round(forexCost));
            recommendation.setEffectiveFee(round(fee));
            recommendation.setNetValue(round(netValue));

            recommendation.setExplanation(explanation);

            results.add(recommendation);
        }

        double minRewards = results.stream()
                .mapToDouble(CardRecommendation::getTotalRewards)
                .min()
                .orElse(0);

        double maxRewards = results.stream()
                .mapToDouble(CardRecommendation::getTotalRewards)
                .max()
                .orElse(0);

        double minLounge = results.stream()
                .mapToDouble(CardRecommendation::getLoungeValue)
                .min()
                .orElse(0);

        double maxLounge = results.stream()
                .mapToDouble(CardRecommendation::getLoungeValue)
                .max()
                .orElse(0);

        double minFee = results.stream()
                .mapToDouble(CardRecommendation::getEffectiveFee)
                .min()
                .orElse(0);

        double maxFee = results.stream()
                .mapToDouble(CardRecommendation::getEffectiveFee)
                .max()
                .orElse(0);

        double minForex = results.stream()
                .mapToDouble(CardRecommendation::getForexCost)
                .min()
                .orElse(0);

        double maxForex = results.stream()
                .mapToDouble(CardRecommendation::getForexCost)
                .max()
                .orElse(0);

        double minNet = results.stream()
                .mapToDouble(CardRecommendation::getNetValue)
                .min()
                .orElse(0);

        double maxNet = results.stream()
                .mapToDouble(CardRecommendation::getNetValue)
                .max()
                .orElse(0);

        for (CardRecommendation card : results) {

            double cashbackScore =
                    normalize(
                            card.getTotalRewards(),
                            minRewards,
                            maxRewards);

            double loungeScore =
                    normalize(
                            card.getLoungeValue(),
                            minLounge,
                            maxLounge);

            double feeScore =
                    1 - normalize(
                            card.getEffectiveFee(),
                            minFee,
                            maxFee);

            double forexScore =
                    1 - normalize(
                            card.getForexCost(),
                            minForex,
                            maxForex);

            double compositeScore =
                    safe(request.getWeightCashback()) * cashbackScore
                    + safe(request.getWeightLounge()) * loungeScore
                    + safe(request.getWeightFee()) * feeScore
                    + safe(request.getWeightForex()) * forexScore;

            double netScore =
                    normalize(
                            card.getNetValue(),
                            minNet,
                            maxNet);

            double finalScore =
                    0.75 * netScore
                    + 0.25 * compositeScore;

            card.setCompositeScore(
                    round(compositeScore));

            card.setFinalScore(
                    round(finalScore));
        }

        results.sort(
                Comparator.comparing(
                        CardRecommendation::getNetValue)
                        .reversed()
        );

        for (int i = 0; i < results.size(); i++) {
            results.get(i).setRank(i + 1);
        }

        return results;
    }

    private double getSpendForCategory(
            RecommendationRequest request,
            String category) {

        switch (category.toLowerCase()) {

            case "online":
                return safe(request.getOnline());

            case "fuel":
                return safe(request.getFuel());

            case "dining":
                return safe(request.getDining());

            case "travel":
                return safe(request.getTravel());

            case "groceries":
                return safe(request.getGroceries());

            case "other":
                return safe(request.getOther());

            default:
                return 0;
        }
    }

    private double calculateReward(
            double spend,
            RewardCategory rule) {

        double reward =
                spend * rule.getRewardRate();

        if (rule.getCapType() == null
                || rule.getCapType().equals("none")) {

            return reward;
        }

        if (rule.getCapType().equals("cashback")) {

            return Math.min(
                    reward,
                    rule.getMonthlyCapAmount()
            );
        }

        if (rule.getCapType().equals("spend")) {

            return Math.min(
                    spend,
                    rule.getMonthlyCapAmount()
            ) * rule.getRewardRate();
        }

        return reward;
    }

    private double calculateAnnualSpend(
            RecommendationRequest request) {

        return (
                safe(request.getOnline())
                        + safe(request.getFuel())
                        + safe(request.getDining())
                        + safe(request.getTravel())
                        + safe(request.getGroceries())
                        + safe(request.getOther())
        ) * 12;
    }

    private double safe(Double value) {
        return value == null ? 0 : value;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    private String buildExplanation(
        CreditCard card,
        double rewards,
        double lounge,
        double fee) {

        if (rewards > 8000) {
            return "Excellent rewards for your spending pattern";
        }

        if (lounge > 0) {
            return "Strong airport lounge benefits";
        }

        if (fee == 0) {
            return "Annual fee waived based on spending";
        }

        return "Balanced overall value";
    }

    private double normalize(
        double value,
        double min,
        double max) {

        if (max == min) {
            return 1.0;
        }

        return (value - min) / (max - min);
    }
}
package com.gauresh.cardadvisor.dto;

public class CardRecommendation {

    private String cardName;
    private String issuer;

    private Double totalRewards;
    private Double loungeValue;
    private Double forexCost;
    private Double effectiveFee;

    private Double netValue;

    private Integer rank;
    private String explanation;

    private Double compositeScore;
    private Double finalScore;


    public CardRecommendation() {
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public Double getTotalRewards() {
        return totalRewards;
    }

    public void setTotalRewards(Double totalRewards) {
        this.totalRewards = totalRewards;
    }

    public Double getLoungeValue() {
        return loungeValue;
    }

    public void setLoungeValue(Double loungeValue) {
        this.loungeValue = loungeValue;
    }

    public Double getForexCost() {
        return forexCost;
    }

    public void setForexCost(Double forexCost) {
        this.forexCost = forexCost;
    }

    public Double getEffectiveFee() {
        return effectiveFee;
    }

    public void setEffectiveFee(Double effectiveFee) {
        this.effectiveFee = effectiveFee;
    }

    public Double getNetValue() {
        return netValue;
    }

    public void setNetValue(Double netValue) {
        this.netValue = netValue;
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public Double getCompositeScore() {
        return compositeScore;
    }

    public void setCompositeScore(Double compositeScore) {
        this.compositeScore = compositeScore;
    }

    public Double getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(Double finalScore) {
        this.finalScore = finalScore;
    }
}
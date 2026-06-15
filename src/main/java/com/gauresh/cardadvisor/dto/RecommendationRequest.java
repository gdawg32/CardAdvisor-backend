package com.gauresh.cardadvisor.dto;

public class RecommendationRequest {

    private Double online;
    private Double fuel;
    private Double dining;
    private Double travel;
    private Double groceries;
    private Double other;

    private Double monthlyForeign;

    private Double annualIncome;

    private Double feeTolerance;

    private Double weightCashback = 0.6;
    private Double weightLounge = 0.2;
    private Double weightFee = 0.15;
    private Double weightForex = 0.05;

    public RecommendationRequest() {
    }

    public Double getOnline() {
        return online;
    }

    public void setOnline(Double online) {
        this.online = online;
    }

    public Double getFuel() {
        return fuel;
    }

    public void setFuel(Double fuel) {
        this.fuel = fuel;
    }

    public Double getDining() {
        return dining;
    }

    public void setDining(Double dining) {
        this.dining = dining;
    }

    public Double getTravel() {
        return travel;
    }

    public void setTravel(Double travel) {
        this.travel = travel;
    }

    public Double getGroceries() {
        return groceries;
    }

    public void setGroceries(Double groceries) {
        this.groceries = groceries;
    }

    public Double getOther() {
        return other;
    }

    public void setOther(Double other) {
        this.other = other;
    }

    public Double getMonthlyForeign() {
        return monthlyForeign;
    }

    public void setMonthlyForeign(Double monthlyForeign) {
        this.monthlyForeign = monthlyForeign;
    }

    public Double getAnnualIncome() {
        return annualIncome;
    }

    public void setAnnualIncome(Double annualIncome) {
        this.annualIncome = annualIncome;
    }

    public Double getFeeTolerance() {
        return feeTolerance;
    }

    public void setFeeTolerance(Double feeTolerance) {
        this.feeTolerance = feeTolerance;
    }

    public Double getWeightCashback() {
        return weightCashback;
    }

    public void setWeightCashback(Double weightCashback) {
        this.weightCashback = weightCashback;
    }

    public Double getWeightLounge() {
        return weightLounge;
    }

    public void setWeightLounge(Double weightLounge) {
        this.weightLounge = weightLounge;
    }

    public Double getWeightFee() {
        return weightFee;
    }

    public void setWeightFee(Double weightFee) {
        this.weightFee = weightFee;
    }

    public Double getWeightForex() {
        return weightForex;
    }

    public void setWeightForex(Double weightForex) {
        this.weightForex = weightForex;
    }
}
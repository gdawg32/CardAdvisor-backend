package com.gauresh.cardadvisor.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "credit_cards")
public class CreditCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String issuer;

    private Double annualFee;

    private Double feeWaiverSpend;

    private Integer loungeVisitsPerYear;

    private Double forexMarkupPercent;

    private Double minIncomeRequired;

    private Boolean supportsForex;

    @OneToMany(
            mappedBy = "card",
            fetch = FetchType.EAGER
    )
    private List<RewardCategory> rewardCategories;

    public CreditCard() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public Double getAnnualFee() {
        return annualFee;
    }

    public void setAnnualFee(Double annualFee) {
        this.annualFee = annualFee;
    }

    public Double getFeeWaiverSpend() {
        return feeWaiverSpend;
    }

    public void setFeeWaiverSpend(Double feeWaiverSpend) {
        this.feeWaiverSpend = feeWaiverSpend;
    }

    public Integer getLoungeVisitsPerYear() {
        return loungeVisitsPerYear;
    }

    public void setLoungeVisitsPerYear(Integer loungeVisitsPerYear) {
        this.loungeVisitsPerYear = loungeVisitsPerYear;
    }

    public Double getForexMarkupPercent() {
        return forexMarkupPercent;
    }

    public void setForexMarkupPercent(Double forexMarkupPercent) {
        this.forexMarkupPercent = forexMarkupPercent;
    }

    public Double getMinIncomeRequired() {
        return minIncomeRequired;
    }

    public void setMinIncomeRequired(Double minIncomeRequired) {
        this.minIncomeRequired = minIncomeRequired;
    }

    public Boolean getSupportsForex() {
        return supportsForex;
    }

    public void setSupportsForex(Boolean supportsForex) {
        this.supportsForex = supportsForex;
    }

    public List<RewardCategory> getRewardCategories() {
        return rewardCategories;
    }

    public void setRewardCategories(List<RewardCategory> rewardCategories) {
        this.rewardCategories = rewardCategories;
    }
}
package com.instaaid.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "subscription_plans")
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 50)
    private String code; // BASIC_CARE, FAMILY_CARE, PREMIUM_CARE

    @Column(nullable = false, length = 50)
    private String tier; // BASIC, FAMILY, PREMIUM

    @Column(nullable = false)
    private Double monthlyPrice;

    @Column(nullable = false)
    private Double annualPrice;

    @Column(columnDefinition = "TEXT")
    private String featuresJson;

    private Integer maxFamilyMembers = 1;

    private Double discountPercentage = 0.0;

    private boolean isActive = true;

    public SubscriptionPlan() {}

    public SubscriptionPlan(Long id, String name, String code, String tier, Double monthlyPrice,
                            Double annualPrice, String featuresJson, Integer maxFamilyMembers,
                            Double discountPercentage, boolean isActive) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.tier = tier;
        this.monthlyPrice = monthlyPrice;
        this.annualPrice = annualPrice;
        this.featuresJson = featuresJson;
        this.maxFamilyMembers = maxFamilyMembers;
        this.discountPercentage = discountPercentage;
        this.isActive = isActive;
    }

    public static SubscriptionPlanBuilder builder() {
        return new SubscriptionPlanBuilder();
    }

    public static class SubscriptionPlanBuilder {
        private Long id;
        private String name;
        private String code;
        private String tier;
        private Double monthlyPrice;
        private Double annualPrice;
        private String featuresJson;
        private Integer maxFamilyMembers = 1;
        private Double discountPercentage = 0.0;
        private boolean isActive = true;

        SubscriptionPlanBuilder() {}

        public SubscriptionPlanBuilder id(Long id) { this.id = id; return this; }
        public SubscriptionPlanBuilder name(String name) { this.name = name; return this; }
        public SubscriptionPlanBuilder code(String code) { this.code = code; return this; }
        public SubscriptionPlanBuilder tier(String tier) { this.tier = tier; return this; }
        public SubscriptionPlanBuilder monthlyPrice(Double monthlyPrice) { this.monthlyPrice = monthlyPrice; return this; }
        public SubscriptionPlanBuilder annualPrice(Double annualPrice) { this.annualPrice = annualPrice; return this; }
        public SubscriptionPlanBuilder featuresJson(String featuresJson) { this.featuresJson = featuresJson; return this; }
        public SubscriptionPlanBuilder maxFamilyMembers(Integer maxFamilyMembers) { this.maxFamilyMembers = maxFamilyMembers; return this; }
        public SubscriptionPlanBuilder discountPercentage(Double discountPercentage) { this.discountPercentage = discountPercentage; return this; }
        public SubscriptionPlanBuilder isActive(boolean isActive) { this.isActive = isActive; return this; }

        public SubscriptionPlan build() {
            return new SubscriptionPlan(id, name, code, tier, monthlyPrice, annualPrice, featuresJson, maxFamilyMembers, discountPercentage, isActive);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getTier() { return tier; }
    public void setTier(String tier) { this.tier = tier; }

    public Double getMonthlyPrice() { return monthlyPrice; }
    public void setMonthlyPrice(Double monthlyPrice) { this.monthlyPrice = monthlyPrice; }

    public Double getAnnualPrice() { return annualPrice; }
    public void setAnnualPrice(Double annualPrice) { this.annualPrice = annualPrice; }

    public String getFeaturesJson() { return featuresJson; }
    public void setFeaturesJson(String featuresJson) { this.featuresJson = featuresJson; }

    public Integer getMaxFamilyMembers() { return maxFamilyMembers; }
    public void setMaxFamilyMembers(Integer maxFamilyMembers) { this.maxFamilyMembers = maxFamilyMembers; }

    public Double getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(Double discountPercentage) { this.discountPercentage = discountPercentage; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}

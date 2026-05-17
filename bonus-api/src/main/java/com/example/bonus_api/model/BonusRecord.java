package com.example.bonus_api.model;

public class BonusRecord {
    private Integer bonusId;          // [cite: 109, 110]
    private Integer employeeId;       // [cite: 111, 112]
    private Integer reviewYear;       // [cite: 113, 114]
    private Integer totalKpiScore;    // [cite: 115, 116]
    private String category;          // [cite: 117, 118]
    private Double bonusPercentage;   // [cite: 119]
    private Double bonusAmount;       // [cite: 120]
    private Double totalCompensation; // [cite: 121]


    public Integer getBonusId() {
        return bonusId;
    }

    public void setBonusId(Integer bonusId) {
        this.bonusId = bonusId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getReviewYear() {
        return reviewYear;
    }

    public void setReviewYear(Integer reviewYear) {
        this.reviewYear = reviewYear;
    }

    public Integer getTotalKpiScore() {
        return totalKpiScore;
    }

    public void setTotalKpiScore(Integer totalKpiScore) {
        this.totalKpiScore = totalKpiScore;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getBonusPercentage() {
        return bonusPercentage;
    }

    public void setBonusPercentage(Double bonusPercentage) {
        this.bonusPercentage = bonusPercentage;
    }

    public Double getBonusAmount() {
        return bonusAmount;
    }

    public void setBonusAmount(Double bonusAmount) {
        this.bonusAmount = bonusAmount;
    }

    public Double getTotalCompensation() {
        return totalCompensation;
    }

    public void setTotalCompensation(Double totalCompensation) {
        this.totalCompensation = totalCompensation;
    }
}
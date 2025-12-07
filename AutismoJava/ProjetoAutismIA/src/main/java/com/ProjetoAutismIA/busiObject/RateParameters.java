package com.ProjetoAutismIA.busiObject;

public class RateParameters {
    private double maxDebtPercentage = 0.40;
    private int minAge = 18;
    private double minSalary = 1400;
    private int minScore = 550;

    public RateParameters() {
    }

    public double getMaxDebtPercentage() {
        return maxDebtPercentage;
    }

    public void setMaxDebtPercentage(double maxDebtPercentage) {
        this.maxDebtPercentage = maxDebtPercentage;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    public double getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(double minSalary) {
        this.minSalary = minSalary;
    }

    public int getMinScore() {
        return minScore;
    }

    public void setMinScore(int minScore) {
        this.minScore = minScore;
    }
}

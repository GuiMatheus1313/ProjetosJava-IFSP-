package com.ProjetoAutismIA.busiObject;

public class Rate {
    private String CreditStatus;
    private double CreditRate;

    public Rate() {
    }

    public Rate(String CreditStatus, double CreditRate) {
        this.CreditStatus = CreditStatus;
        this.CreditRate = CreditRate;
    }

    public String getCreditStatus() {
        return CreditStatus;
    }

    public void setCreditStatus(String creditStatus) {
        this.CreditStatus = creditStatus;
    }

    public double getCreditRate() {
        return CreditRate;
    }

    public void setCreditRate(double creditRate) {
        this.CreditRate = creditRate;
    }
}

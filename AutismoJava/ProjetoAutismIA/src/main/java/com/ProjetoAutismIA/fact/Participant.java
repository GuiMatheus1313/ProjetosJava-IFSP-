package com.ProjetoAutismIA.fact;

public class Participant {

    private String name;
    private int age;
    private int creditScore;
    private long annualSalary;
    private long existingDebt;
    private long loanAmount;

    private boolean customerMoreThan2Years;
    private boolean priorApprovedCredit;

    public Participant() {
    }

    public Participant(String name, int age, int creditScore, long annualSalary, long existingDebt, long loanAmount) {
        this.name = name;
        this.age = age;
        this.creditScore = creditScore;
        this.annualSalary = annualSalary;
        this.existingDebt = existingDebt;
        this.loanAmount = loanAmount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(int creditScore) {
        this.creditScore = creditScore;
    }

    public long getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(long annualSalary) {
        this.annualSalary = annualSalary;
    }

    public long getExistingDebt() {
        return existingDebt;
    }

    public void setExistingDebt(long existingDebt) {
        this.existingDebt = existingDebt;
    }

    public long getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(long loanAmount) {
        this.loanAmount = loanAmount;
    }

    public boolean isCustomerMoreThan2Years() {
        return customerMoreThan2Years;
    }

    public void setCustomerMoreThan2Years(boolean customerMoreThan2Years) {
        this.customerMoreThan2Years = customerMoreThan2Years;
    }

    public boolean isPriorApprovedCredit() {
        return priorApprovedCredit;
    }

    public void setPriorApprovedCredit(boolean priorApprovedCredit) {
        this.priorApprovedCredit = priorApprovedCredit;
    }
}

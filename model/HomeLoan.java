package model;

public class HomeLoan extends LoanManager {

    private double propertyValue;

    public HomeLoan() {}

    public HomeLoan(double propertyValue) {
        this.propertyValue = propertyValue;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.08;
    }

    @Override
    public boolean checkEligibility() {
        return propertyValue > getLoanAmount();
    }

    @Override
    public void generateLoanReport() {
        System.out.println("Home Loan Report: " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", Property Value: " + propertyValue;
    }
}
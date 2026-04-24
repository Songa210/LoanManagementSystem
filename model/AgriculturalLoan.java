package model;

public class AgriculturalLoan extends LoanManager {

    private double farmSize;

    public AgriculturalLoan() {}

    public AgriculturalLoan(double farmSize) {
        this.farmSize = farmSize;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.07;
    }

    @Override
    public boolean checkEligibility() {
        return farmSize > 1;
    }

    @Override
    public void generateLoanReport() {
        System.out.println("Agricultural Loan Report: " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", Farm Size: " + farmSize;
    }
}
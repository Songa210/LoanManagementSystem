package model;

public class PersonalLoan extends LoanManager {

    private String purpose;

    public PersonalLoan() {}

    public PersonalLoan(String purpose) {
        this.purpose = purpose;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.10;
    }

    @Override
    public boolean checkEligibility() {
        return getLoanAmount() <= 5000000;
    }

    @Override
    public void generateLoanReport() {
        System.out.println("Personal Loan Report: " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", Purpose: " + purpose;
    }
}
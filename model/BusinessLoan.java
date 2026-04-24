package model;

public class BusinessLoan extends LoanManager {

    private String businessName;

    public BusinessLoan() {}

    public BusinessLoan(String businessName) {
        this.businessName = businessName;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.12;
    }

    @Override
    public boolean checkEligibility() {
        return getLoanAmount() <= 20000000;
    }

    @Override
    public void generateLoanReport() {
        System.out.println("Business Loan Report: " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", Business: " + businessName;
    }
}
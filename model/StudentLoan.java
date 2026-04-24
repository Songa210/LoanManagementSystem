package model;

public class StudentLoan extends LoanManager {

    private String universityName;

    public StudentLoan() {}

    public StudentLoan(String universityName) {
        this.universityName = universityName;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.05;
    }

    @Override
    public boolean checkEligibility() {
        return true;
    }

    @Override
    public void generateLoanReport() {
        System.out.println("Student Loan Report: " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", University: " + universityName;
    }
}
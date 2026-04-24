package model;

public class CarLoan extends LoanManager {

    private String carModel;

    public CarLoan() {}

    public CarLoan(String carModel) {
        this.carModel = carModel;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.09;
    }

    @Override
    public boolean checkEligibility() {
        return getLoanAmount() <= 3000000;
    }

    @Override
    public void generateLoanReport() {
        System.out.println("Car Loan Report: " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", Car Model: " + carModel;
    }
}
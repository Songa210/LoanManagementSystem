package model;

import service.Payable;

public class LoanManager extends Loan implements Payable {

    private String officerName;
    private String branchLocation;
    private double remainingBalance;

   
    public LoanManager() {}

    public LoanManager(String loanId, String loanType, double loanAmount,
                       double interestRate, int duration, String status,
                       String officerName, String branchLocation) {

        super(loanId, loanType, loanAmount, interestRate, duration, status);
        this.officerName = officerName;
        this.branchLocation = branchLocation;
        this.remainingBalance = loanAmount;
    }

  
    public String getOfficerName() { return officerName; }
    public void setOfficerName(String officerName) { this.officerName = officerName; }

    public String getBranchLocation() { return branchLocation; }
    public void setBranchLocation(String branchLocation) { this.branchLocation = branchLocation; }

  

    @Override
    public double calculateInterest() {
        return getLoanAmount() * getInterestRate();
    }

    @Override
    public double calculateMonthlyInstallment() {
        return calculateTotalRepayment() / getDuration();
    }

    @Override
    public boolean checkEligibility() {
        return getLoanAmount() > 0 && getLoanAmount() <= 10000000;
    }

    @Override
    public void approveLoan() {
        setStatus("Approved");
    }

    @Override
    public void rejectLoan() {
        setStatus("Rejected");
    }

    @Override
    public double calculateTotalRepayment() {
        return getLoanAmount() + calculateInterest();
    }

    @Override
    public void generateLoanReport() {
        System.out.println(this.toString());
    }

    @Override
    public boolean validateLoanDetails() {
        return getLoanAmount() > 0 && getInterestRate() > 0 && getDuration() > 0;
    }

    @Override
    public void processPayment(double amount) {
        remainingBalance -= amount;
    }

    @Override
    public double calculateRemainingBalance() {
        return remainingBalance;
    }

    @Override
    public void generatePaymentReceipt() {
        System.out.println("Payment successful. Remaining balance: " + remainingBalance);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Officer: " + officerName +
                ", Branch: " + branchLocation;
    }
}
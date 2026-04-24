package model;

public abstract class Loan {

    private String loanId;
    private String loanType;
    private double loanAmount;
    private double interestRate;
    private int duration;
    private String status;

    // Default constructor
    public Loan() {}

    // Parameterized constructor
    public Loan(String loanId, String loanType, double loanAmount,
                double interestRate, int duration, String status) {
        this.loanId = loanId;
        this.loanType = loanType;
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.duration = duration;
        this.status = status;
    }

    // Getters and Setters
    public String getLoanId() { return loanId; }
    public void setLoanId(String loanId) { this.loanId = loanId; }

    public String getLoanType() { return loanType; }
    public void setLoanType(String loanType) { this.loanType = loanType; }

    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // Abstract methods
    public abstract double calculateInterest();
    public abstract double calculateMonthlyInstallment();
    public abstract boolean checkEligibility();
    public abstract void approveLoan();
    public abstract void rejectLoan();
    public abstract double calculateTotalRepayment();
    public abstract void generateLoanReport();
    public abstract boolean validateLoanDetails();

    @Override
    public String toString() {
        return "Loan ID: " + loanId +
                ", Type: " + loanType +
                ", Amount: " + loanAmount +
                ", Interest Rate: " + interestRate +
                ", Duration: " + duration +
                ", Status: " + status;
    }
}
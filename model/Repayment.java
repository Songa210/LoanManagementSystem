package model;

public class Repayment {

    private String paymentId;
    private Loan loan;
    private double amountPaid;
    private String paymentDate;
    private double remainingBalance;

    public Repayment() {}

    public Repayment(String paymentId, Loan loan, double amountPaid,
                     String paymentDate, double remainingBalance) {
        this.paymentId = paymentId;
        this.loan = loan;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.remainingBalance = remainingBalance;
    }

    public void updateRemainingBalance(double payment) {
        this.remainingBalance -= payment;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId +
                ", Paid: " + amountPaid +
                ", Remaining: " + remainingBalance;
    }
}
package main;

import factory.LoanFactory;
import java.util.Scanner;
import model.Customer;
import model.Loan;
import model.LoanManager;
import model.Repayment;   
import util.InputValidator;

public class LoanSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== LOAN MANAGEMENT SYSTEM =====");

        
        String loanType;

        while (true) {
            System.out.print("Enter loan type (personal, home, car, business, student, agricultural): ");
            loanType = sc.nextLine();

            if (!InputValidator.isEmpty(loanType) && InputValidator.isValidLoanType(loanType)) {
                break;
            } else {
                System.out.println("Invalid loan type. Try again.");
            }
        }

        
        Loan loan = LoanFactory.createLoan(loanType);

      
        double amount;
        while (true) {
            System.out.print("Enter loan amount: ");
            try {
                amount = Double.parseDouble(sc.nextLine());
                if (InputValidator.isValidNumber(amount)) break;
                else System.out.println("Amount must be positive.");
            } catch (Exception e) {
                System.out.println("Invalid number.");
            }
        }

        double interest;
        while (true) {
            System.out.print("Enter interest rate: ");
            try {
                interest = Double.parseDouble(sc.nextLine());
                if (InputValidator.isValidInterest(interest)) break;
                else System.out.println("Invalid interest rate.");
            } catch (Exception e) {
                System.out.println("Invalid number.");
            }
        }

        int duration;
        while (true) {
            System.out.print("Enter duration (months): ");
            try {
                duration = Integer.parseInt(sc.nextLine());
                if (duration > 0) break;
                else System.out.println("Duration must be positive.");
            } catch (Exception e) {
                System.out.println("Invalid number.");
            }
        }

    
        loan.setLoanId("LN001");
        loan.setLoanType(loanType);
        loan.setLoanAmount(amount);
        loan.setInterestRate(interest / 100); 
        loan.setDuration(duration);

        
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone (10 digits): ");
        String phone = sc.nextLine();

        Customer customer = new Customer("C001", name, "1234567890123456", phone);

        
        if (loan.checkEligibility()) {
            loan.approveLoan();
            System.out.println("Loan Approved!");
        } else {
            loan.rejectLoan();
            System.out.println("Loan Rejected!");
        }

       
        System.out.println("\n--- LOAN DETAILS ---");
        loan.generateLoanReport();

        System.out.println("\n--- CUSTOMER DETAILS ---");
        System.out.println(customer);

       
        if (loan instanceof LoanManager) {
            LoanManager manager = (LoanManager) loan;

            double payment;
            while (true) {
                System.out.print("Enter payment amount: ");
                try {
                    payment = Double.parseDouble(sc.nextLine());
                    if (payment > 0) break;
                    else System.out.println("Payment must be positive.");
                } catch (Exception e) {
                    System.out.println("Invalid number.");
                }
            }

            manager.processPayment(payment);
            manager.generatePaymentReceipt();

            // Repayment record
            Repayment repayment = new Repayment(
                    "P001", loan, payment, "2026-04-07",
                    manager.calculateRemainingBalance()
            );

            System.out.println("\n--- REPAYMENT DETAILS ---");
            System.out.println(repayment);
        }

        System.out.println("\n===== SYSTEM END =====");

        sc.close();
    }
}
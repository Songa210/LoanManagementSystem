package factory;

import model.*;

public class LoanFactory {

    public static Loan createLoan(String type) {

        if (type == null) return null;

        switch(type.toLowerCase()) {

            case "personal":
                return new PersonalLoan();

            case "home":
                return new HomeLoan();

            case "car":
                return new CarLoan();

            case "business":
                return new BusinessLoan();

            case "student":
                return new StudentLoan();

            case "agricultural":
                return new AgriculturalLoan();

            default:
                return null;
        }
    }
}
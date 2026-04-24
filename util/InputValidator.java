package util;

public class InputValidator {

    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    public static boolean isValidLoanType(String type) {

        if (type == null) return false;

        switch(type.toLowerCase()) {

            case "personal":
            case "home":
            case "car":
            case "business":
            case "student":
            case "agricultural":
                return true;

            default:
                return false;
        }
    }

    public static boolean isValidNumber(double number) {
        return number > 0;
    }

    public static boolean isValidInterest(double interest) {
        return interest > 0 && interest <= 100;
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }

    public static boolean isValidNationalId(String id) {
        return id.matches("\\d{16}");
    }
}
package model;

public class Customer {

    private String customerId;
    private String customerName;
    private String nationalId;
    private String phoneNumber;

    public Customer() {}

    public Customer(String customerId, String customerName,
                    String nationalId, String phoneNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.nationalId = nationalId;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId +
                ", Name: " + customerName +
                ", Phone: " + phoneNumber;
    }
}
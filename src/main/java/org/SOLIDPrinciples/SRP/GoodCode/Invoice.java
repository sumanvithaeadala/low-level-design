package org.SOLIDPrinciples.SRP.GoodCode;

public class Invoice {

    private double amount;
    private String customerName;
    private String customerId;
    private String customerEmail;

    public Invoice(double amount, String customerName, String customerId, String customerEmail) {
        this.amount = amount;
        this.customerName = customerName;
        this.customerId = customerId;
        this.customerEmail = customerEmail;
    }

    public double getAmount() {
        return amount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void generateInvoice() {
        // Code to generate invoice
        System.out.println("Generating invoice for " + customerName + " with amount: " + amount);
    }
}

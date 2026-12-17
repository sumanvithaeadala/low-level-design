package org.SOLIDPrinciples.OpenClosedPrinciple.GoodCode;

public class UPI implements PaymentMethod {

     /*
    when we add this new class, we simply implement the PaymentMethod interface and provide the implementation for the pay method. This way, we can process UPI payments without modifying any existing code, adhering to the Open/Closed Principle.
     */

    private String upiId;
    private double amount;

    public UPI(String upiId) {
        this.upiId = upiId;
    }

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing UPI payment of $" + amount + " for UPI ID: " + upiId);
    }
}

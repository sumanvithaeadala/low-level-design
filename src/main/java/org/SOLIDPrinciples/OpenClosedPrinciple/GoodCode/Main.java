package org.SOLIDPrinciples.OpenClosedPrinciple.GoodCode;

public class Main {

    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();

        paymentProcessor.processPayment(new CreditCard("1234-5678-9012-3456", "John Doe", "12/10/2025"), 10000.0);
        paymentProcessor.processPayment(new DebitCard("9876-5432-1098-7654", "Jane Smith", "11/09/2024"), 5000.0);

        //added new payment method UPI without modifying existing code
        paymentProcessor.processPayment(new UPI("123-456-789"), 15000.0);
    }
}

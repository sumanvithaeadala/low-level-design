package org.BehaviouralPatterns.StrategyPattern;

// this violates the open/closed principle because if we want to add a new payment method, we have to modify the existing code in PaymentService class
class PaymentService {

    public void processPayment(String paymentMethod, double amount) {
        if (paymentMethod.equalsIgnoreCase("creditcard")) {
            System.out.println("Processing credit card payment of $" + amount);
            // Add credit card processing logic here
        } else if (paymentMethod.equalsIgnoreCase("paypal")) {
            System.out.println("Processing PayPal payment of $" + amount);
            // Add PayPal processing logic here
        } else if (paymentMethod.equalsIgnoreCase("bitcoin")) {
            System.out.println("Processing Bitcoin payment of $" + amount);
            // Add Bitcoin processing logic here
        } else {
            System.out.println("Unsupported payment method: " + paymentMethod);
        }
    }
}

public class WithoutStrategyPattern {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();

        paymentService.processPayment("creditcard", 100.0);
        paymentService.processPayment("paypal", 200.0);
        paymentService.processPayment("bitcoin", 300.0);
        paymentService.processPayment("unsupportedMethod", 400.0);
    }

}

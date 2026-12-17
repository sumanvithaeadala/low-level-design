package org.StructuralPatterns.FacadePattern.Solution;

public class PaymentService {

    public void processPayment(String orderId, double amount) {
        // Logic to process payment
        System.out.println("Processing payment for order: " + orderId + ", Amount: $" + amount);
    }
}

package org.StructuralPatterns.FacadePattern.Problem;

public class Client {

    public static void main(String[] args) {
        String userId = "user123";
        double amount = 100.0;

        UserService userService = new UserService();
        PaymentService paymentService = new PaymentService();

        if (userService.isValidUser(userId)) {
            boolean paymentSuccess = paymentService.processPayment(userId, amount);
            if (paymentSuccess) {
                System.out.println("Payment processed successfully for user: " + userId);
            } else {
                System.out.println("Payment failed for user: " + userId);
            }
        } else {
            System.out.println("Invalid user: " + userId);
        }
    }
}

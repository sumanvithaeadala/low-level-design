package org.SOLIDPrinciples.OpenClosedPrinciple.BadCode;

public class PaymentProcessor {

        /*
           Open/Closed Principle: Any new code should be added by extending the existing code, not by modifying it.
           Adding new functionality to a system using inheritance or interfaces allows us to extend the behavior of a class without modifying its existing code. This promotes code reusability and maintainability.
           In this example, if we want to add a new payment method, we would have to modify the processPayment method, which violates the Open/Closed Principle. Instead, we should create separate classes for each payment method and use polymorphism to process payments without modifying existing code.
         */

    public void processPayment(String paymentMethod, double amount) {
        if(paymentMethod.equalsIgnoreCase("Credit Card")){
            System.out.println("Processing credit card payment of amount: " + amount);
        } else if(paymentMethod.equalsIgnoreCase("Debit Card")){
            System.out.println("Processing PayPal payment of amount: " + amount);
        } else if(paymentMethod.equalsIgnoreCase("UPI")){
            System.out.println("Processing UPI payment of amount: " + amount);
        } else if(paymentMethod.equalsIgnoreCase("Net Banking")){
            System.out.println("Processing Net Banking payment of amount: " + amount);
        } else {
            throw new IllegalArgumentException("Unsupported payment method: " + paymentMethod);
        }
    }
}

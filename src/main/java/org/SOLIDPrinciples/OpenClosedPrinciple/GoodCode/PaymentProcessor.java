package org.SOLIDPrinciples.OpenClosedPrinciple.GoodCode;

public class PaymentProcessor {

    public void processPayment(PaymentMethod paymentMethod, double amount) {
        paymentMethod.pay(amount);
    }
}

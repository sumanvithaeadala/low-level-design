package org.BehaviouralPatterns.StrategyPattern;

interface PaymentMethod {
    void processPayment(double amount);
}

class PaymentServiceII implements PaymentMethod {
    private PaymentMethod paymentMethod;

    public PaymentServiceII(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment(double amount) {
        paymentMethod.processPayment(amount);
    }
}

class CreditCardPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }
}

class PayPalPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}

class UPIPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing UPI payment of $" + amount);
    }
}

class DebitCardPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing debit card payment of $" + amount);
    }
}

public class WithStrategyPattern {

    public static void main(String[] args) {
        PaymentServiceII creditCardPaymentService = new PaymentServiceII(new CreditCardPayment());
        PaymentServiceII payPalPaymentService = new PaymentServiceII(new PayPalPayment());
        PaymentServiceII upiPaymentService = new PaymentServiceII(new UPIPayment());
        PaymentServiceII debitCardPaymentService = new PaymentServiceII(new DebitCardPayment());

        creditCardPaymentService.processPayment(100.0);
        payPalPaymentService.processPayment(200.0);
        upiPaymentService.processPayment(300.0);
        debitCardPaymentService.processPayment(400.0);
    }

}

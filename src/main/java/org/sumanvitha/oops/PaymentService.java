package org.sumanvitha.oops;

import java.util.HashMap;

public class PaymentService{

    //Storing + making payments
    HashMap<String, PaymentMethod> paymentMethods;

    PaymentService() {
        paymentMethods = new HashMap<>();
    }

    public void addPaymentMethod(String id, PaymentMethod method){
        paymentMethods.put(id, method);
    }

    public void makePayment(String id){
        PaymentMethod method = paymentMethods.get(id);
        if(method != null){
            method.pay(); // Run time polymorphism - the actual method that gets called depends on the type of PaymentMethod (CreditCard, DebitCard, UPI, Wallet)
        } else {
            System.out.println("Payment method not found for ID: " + id);
        }
    }


}

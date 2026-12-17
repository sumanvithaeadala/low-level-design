package org.sumanvitha.oops;

public class CreditCard extends Card implements PaymentMethod{

    public CreditCard(String cardNumber, String cardUserName) {
        super(cardNumber, cardUserName);
    }

    @Override
    public void pay() {
        System.out.println("Payment done using Credit Card" + getCardNumber());
    }
}

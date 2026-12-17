package org.sumanvitha.oops;

public class DebitCard extends Card implements PaymentMethod{

    public DebitCard(String cardNumber, String cardUserName) {
        super(cardNumber, cardUserName);
    }

    @Override
    public void pay() {
        System.out.println("Payment done using Debit Card" + getCardUserName());
    }
}
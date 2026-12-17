package org.SOLIDPrinciples.OpenClosedPrinciple.GoodCode;

public class CreditCard implements PaymentMethod{

    private String cardNumber;
    private String cardHolderName;
    private String expirationDate;
    private double amount;

    public CreditCard(String cardNumber, String cardHolderName, String expirationDate) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expirationDate = expirationDate;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing credit card payment for " + cardHolderName + " with card number: " + cardNumber);
    }
}

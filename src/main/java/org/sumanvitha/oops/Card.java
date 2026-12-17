package org.sumanvitha.oops;

abstract public class Card {

    private String cardNumber;
    private String cardUserName;

    public Card(String cardNumber, String cardUserName) {
        this.cardNumber = cardNumber;
        this.cardUserName = cardUserName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardUserName() {
        return cardUserName;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCardUserName(String cardUserName) {
        this.cardUserName = cardUserName;
    }


}

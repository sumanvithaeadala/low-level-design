package org.sumanvitha.oops;

public interface PaymentMethod {

    //we have CreditCard, DebitCard, UPI, Wallet as payment methods. So we add this interface to support pay() and each class implements this function

    void pay();

}

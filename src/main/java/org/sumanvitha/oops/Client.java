package org.sumanvitha.oops;

public class Client {

    public static void main(String[] args){
        PaymentService paymentService = new PaymentService();
        paymentService.addPaymentMethod("SumanvithaDebitCard", new DebitCard("1234-567", "Sumanvitha"));
        paymentService.addPaymentMethod("SumanvithaCreditCard", new CreditCard("5678-1234", "Sumanvitha"));
        paymentService.addPaymentMethod("SumanvithaUPI", new UPI("sumanvitha@upi"));
        paymentService.addPaymentMethod("SumanvithaWallet", new Wallet("sumanvitha@wallet"));

//        paymentService.makePayment("SumanvithaDebitCard");
        paymentService.makePayment("SumanvithaCreditCard");
//        paymentService.makePayment("SumanvithaUPI");
    }




}

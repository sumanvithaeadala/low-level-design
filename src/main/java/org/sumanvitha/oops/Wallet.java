package org.sumanvitha.oops;

public class Wallet implements  PaymentMethod{

    public Wallet(String walletName) {
        this.walletName = walletName;
    }

    private String walletName;

    public String getWalletName(){
        return walletName;
    }

    public void setWalletName(String walletName){
        this.walletName = walletName;
    }

    @Override
    public void pay() {
        System.out.println("Payment done using Wallet with Wallet Name: " + walletName);
    }
}

package org.sumanvitha.oops;

public class UPI implements PaymentMethod{

    public UPI(String upiId) {
        this.upiId = upiId;
    }

    private String upiId;

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay() {
        System.out.println("Payment done using UPI with UPI ID: " + upiId);
    }
}

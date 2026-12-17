package org.SOLIDPrinciples.SRP.BadCode;

public class Invoice {

    /*
       SRP - Single Responsibility Principle states that a class should have
         only one reason to change, meaning it should have only one responsibility.
         In this example, the Invoice class is responsible for generating the invoice,
            saving it in the database, and sending email notifications. This violates the SRP
                because if we need to change the way invoices are generated, we would also need to change
                the code for saving the invoice and sending email notifications, which can lead to bugs and maintenance issues.
     */
    private double amount;
    private String customerName;
    private String customerId;
    private String customerEmail;

    public Invoice(double amount, String customerName, String customerId, String customerEmail) {
        this.amount = amount;
        this.customerName = customerName;
        this.customerId = customerId;
        this.customerEmail = customerEmail;
    }

    public void generateInvoice() {
        // Code to generate invoice
        System.out.println("Generating invoice for " + customerName + " with amount: " + amount);
    }

    public void saveInvoiceInDatabase() {
        // Code to save invoice in database
        System.out.println("Saving invoice for " + customerName + " in database.");
    }

    public void sendEmailNotification() {
        // Code to send email notification
        System.out.println("Sending email notification to " + customerEmail);
    }
}

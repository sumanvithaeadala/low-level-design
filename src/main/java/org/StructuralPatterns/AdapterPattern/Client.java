package org.StructuralPatterns.AdapterPattern;

public class Client {

    public static void main(String[] args) {
        NotificationService notificationService = new EmailNotificationService();
        notificationService.send("sumanvitha.eadala89@gmail.com", "Order Confirmation", "We are pleased to inform you that your order has been confirmed. Thank you for shopping with us!");

        NotificationService sendGridAdapter = new SendGridAdapter(new SendGridService());
        sendGridAdapter.send("sumanvitha.eadala89@gmail.com", "Order Confirmation", "We are pleased to inform you that your order has been confirmed. Thank you for shopping with us!");

    }
}

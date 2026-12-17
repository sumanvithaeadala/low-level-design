package org.SOLIDPrinciples.DIP.GoodCode;

public class WhatsappService implements NotificationChannel{

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending WhatsApp notification: " + message);
    }
}

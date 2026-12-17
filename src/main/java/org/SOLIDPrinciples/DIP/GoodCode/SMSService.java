package org.SOLIDPrinciples.DIP.GoodCode;

public class SMSService implements NotificationChannel{

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending SMS notification: " + message);
    }
}

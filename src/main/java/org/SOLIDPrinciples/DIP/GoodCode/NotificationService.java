package org.SOLIDPrinciples.DIP.GoodCode;

public class NotificationService {

    private NotificationChannel channel;

    public NotificationService(NotificationChannel channel) {
        this.channel = channel;
    }

    public void sendNotification(String message) {
        channel.sendNotification(message);
    }
}

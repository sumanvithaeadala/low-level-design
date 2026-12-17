package org.StructuralPatterns.AdapterPattern;

public class EmailNotificationService implements NotificationService {

    @Override
    public void send(String to, String subject, String body) {
        // Logic to send email notification
        System.out.println("Sending email to: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
    }
}

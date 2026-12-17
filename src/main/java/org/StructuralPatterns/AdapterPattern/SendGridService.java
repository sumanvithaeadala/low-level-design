package org.StructuralPatterns.AdapterPattern;

public class SendGridService {

    public void sendEmail(String recipient, String title, String content) {
        // Logic to send email using SendGrid API
        System.out.println("Sending email via SendGrid to: " + recipient);
        System.out.println("Subject: " + title);
        System.out.println("Body: " + content);
    }
}

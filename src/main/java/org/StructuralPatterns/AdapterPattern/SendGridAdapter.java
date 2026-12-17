package org.StructuralPatterns.AdapterPattern;

public class SendGridAdapter implements NotificationService {

    private SendGridService sendGridService;

    public SendGridAdapter(SendGridService sendGridService) {
        this.sendGridService = sendGridService;
    }

    //Adapter method to adapt the send method of NotificationService to the sendEmail method of SendGridService
    @Override
    public void send(String to, String subject, String body) {
        sendGridService.sendEmail(to, subject, body);
    }
}

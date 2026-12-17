package org.SOLIDPrinciples.DIP.BadCode;

public class NotificationService {

    private EmailService emailService;
    private SMSService smsService;

    public NotificationService() {
        this.emailService = new EmailService();
        this.smsService = new SMSService();
    }

    public void notifyByEmail() {
        emailService.sendEmailNotification();
    }

    public void notifyBySMS() {
        smsService.sendSMSNotification();
    }
}

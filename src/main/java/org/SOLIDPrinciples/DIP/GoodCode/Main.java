package org.SOLIDPrinciples.DIP.GoodCode;

public class Main {

    public static void main(String[] args) {
       NotificationService notificationService = new NotificationService(new EmailService());
       notificationService.sendNotification("Hello, happy to connect with you via email!");

       notificationService = new NotificationService(new SMSService());
       notificationService.sendNotification("Hello, happy to connect with you via SMS!");

       /*
       If we want to create a new notification method Whatsapp, we can simply create a new class that implements the NotificationChannel interface and pass it to the NotificationService without modifying the existing code. This adheres to the Dependency Inversion Principle, as high-level modules (NotificationService) do not depend on low-level modules (EmailService, SMSService), but both depend on abstractions (NotificationChannel).

       Dependency Inversion Principle (DIP) states that high-level modules should not depend on low-level modules. Both should depend on abstractions.
       In this example, the NotificationService (high-level module) depends on the NotificationChannel interface (abstraction), and the concrete implementations (EmailService, SMSService, WhatsappService) are low-level modules that also depend on the same abstraction. This design allows for flexibility and maintainability, as we can easily add new notification channels without modifying the existing code.
        */

    }
}

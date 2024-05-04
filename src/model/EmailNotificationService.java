package model;

public class EmailNotificationService implements NotificationService {
    private String emailAddress;

    public EmailNotificationService(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void sendNotification(String message) {
        // Simulate sending an email
        System.out.println("Sending email to " + emailAddress + ": " + message);
        // Here, integrate with an email sending library like JavaMail
    }
}
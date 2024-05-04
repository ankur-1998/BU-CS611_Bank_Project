package model;

public class SMSNotificationService implements NotificationService {
    private String phoneNumber;

    public SMSNotificationService(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void sendNotification(String message) {
        // Simulate sending an SMS
        System.out.println("Sending SMS to " + phoneNumber + ": " + message);
        // Here, integrate with an SMS gateway like Twilio or Nexmo
    }
}

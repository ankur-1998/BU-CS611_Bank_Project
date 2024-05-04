package model;

public class InAppNotificationService implements NotificationService {
    private String userId;

    public InAppNotificationService(String userId) {
        this.userId = userId;
    }

    @Override
    public void sendNotification(String message) {
        // Simulate sending an in-app notification
        System.out.println("Sending in-app notification to user " + userId + ": " + message);
        // Integration with an in-app notification system can be developed here
    }
}
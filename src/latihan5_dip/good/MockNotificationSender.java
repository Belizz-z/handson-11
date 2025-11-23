package latihan5_dip.good;

public class MockNotificationSender implements NotificationSender {
    @Override
    public void sendNotification(String recipient, String message) {
        System.out.println("[MockNotificationSender] NOTIFICATION MOCK: Notification sent to " + recipient);
    }
}
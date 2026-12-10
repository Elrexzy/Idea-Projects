import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NotificationCenterTest {

    @Test
    public void testThatICanSendNotificationThroughSms() {
        NotificationCenter notification = new NotificationCenter(new SmsNotification(), "Welcome to semicolon through SMS");

        assertTrue(notification.sendNotification());
    }

    @Test
    public void testThatICanSendNotificationThroughEmail() {
        NotificationCenter notification = new NotificationCenter(new EmailNotification(), "Welcome to semicolon through Email");

        assertTrue(notification.sendNotification());
    }

    @Test
    public void testThatICanSendNotificationThroughPushNotification() {
        NotificationCenter notification = new NotificationCenter(new PushNotification(), "Welcome to semicolon through Push Notification");

        assertTrue(notification.sendNotification());
    }
}
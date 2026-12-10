public class PushNotification implements NotificationChannel {

    @Override
    public boolean send(String message) {
        System.out.println("Sending Push Notification: " + message);

        return true;
    }
}
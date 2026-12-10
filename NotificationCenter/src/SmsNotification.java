public class SmsNotification implements NotificationChannel {

    @Override
    public boolean send(String message) {
        System.out.println("Sending SMS: " + message);

        return true;
    }
}
public class EmailNotification implements NotificationChannel {

    @Override
    public boolean send(String message) {
        System.out.println("Sending Email: " + message);

        return true;
    }
}
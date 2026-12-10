public class NotificationCenter {

    private NotificationChannel channel;
    private String message;

    public NotificationCenter(NotificationChannel channel, String message) {
        this.channel = channel;
        this.message = message;
    }

    public boolean sendNotification() {
        return channel.send(message);
    }
}


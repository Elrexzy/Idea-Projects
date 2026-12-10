public class Main {

    public static void main(String[] args) {

        NotificationCenter sms = new NotificationCenter(
                new SmsNotification(),
                "Hello, this is an SMS!"
        );

        sms.sendNotification();


        NotificationCenter email = new NotificationCenter(
                new EmailNotification(),
                "Hello, this is an Email!"
        );

        email.sendNotification();


        NotificationCenter push = new NotificationCenter(
                new PushNotification(),
                "Hello, this is a Push Notification!"
        );

        push.sendNotification();
    }
}
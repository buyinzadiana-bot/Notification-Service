public class Main {

    public static void main(String[] args) {

        NotificationService email = new EmailNotification();
        email.sendNotification("Welcome via Email!");

        NotificationService sms = new SMSNotification();
        sms.sendNotification("Meeting reminder!");

        NotificationService push = new PushNotification();
        push.sendNotification("New message received!");

    }
}

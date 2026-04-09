package problem4;

public class App {
    public static void main(String[] args) {
        INotification email = new EmailService();
        NotificationManager manager = new NotificationManager(email);
        manager.notify("hello");

        INotification sms = new SMSService();
        NotificationManager manager2 = new NotificationManager(sms);
        manager2.notify("hello");

        INotification pushNoService = new PushNotificaionService();
        NotificationManager manager3 = new NotificationManager(pushNoService);
        manager3.notify("hello");
    }
}

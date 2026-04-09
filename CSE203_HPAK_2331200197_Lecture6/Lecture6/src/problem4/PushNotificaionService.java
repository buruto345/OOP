package problem4;

public class PushNotificaionService implements INotification {

    @Override
    public void send(String message) {
        System.out.println("Push Notification Service " + message);
    }

}

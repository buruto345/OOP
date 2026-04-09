package problem4;

public class NotificationManager {
    private INotification iNotification;

    public NotificationManager(INotification iNotification) {
        this.iNotification = iNotification;
    }
    
    public void notify (String message) {
        iNotification.send(message);
    }
}

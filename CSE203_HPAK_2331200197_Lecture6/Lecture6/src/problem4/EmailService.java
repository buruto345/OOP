package problem4;

public class EmailService implements INotification {

    @Override
    public void send(String message) {
        System.out.println("From Email: " + message);
    }

}

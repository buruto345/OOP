package problem4;

public class SMSService implements INotification{

    @Override
    public void send(String message) {
        System.out.println("From SMS: "+ message);
    }
    
}

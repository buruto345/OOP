package problem5;

public class SMSSubscriber implements Observer{

    @Override
    public String update(String messager) {
        return "SMS Subscriber: "+messager;
    }
    
}

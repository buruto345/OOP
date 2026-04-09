package problem5;

public class EmailSubscriber implements Observer{

    @Override
    public String update(String messager) {
        return "Email Subscriber: "+messager;
    }
    
}

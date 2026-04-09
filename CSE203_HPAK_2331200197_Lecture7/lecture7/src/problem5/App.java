package problem5;

public class App {
    public static void main(String[] args) {
        Subject agency = new NewAgency();

        Observer ob1 = new EmailSubscriber();
        agency.addObserver(ob1);

        Observer ob2 = new SMSSubscriber();
        agency.addObserver(ob2);

        agency.notifyObserver("Breaking new!");
    }
}

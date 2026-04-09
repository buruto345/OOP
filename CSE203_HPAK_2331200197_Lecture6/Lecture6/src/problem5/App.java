package problem5;

public class App {
    public static void main(String[] args) {
        Item item1 = new Item(10, 1, 30);
        OrderProcess process1 = new OrderProcess();
        process1.setOrderVadicator(new PositiveValueVadicator());
        process1.setPayment(new CreditCard());
        process1.setFulfillment(new OrderFulfillment(new FastShipping()));
        process1.executeOrder(item1);
    }
}

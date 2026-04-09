package problem5;

public class Cash implements PaymentMethod{

    @Override
    public void pay(int amountMoney) {
        System.out.println("Pay "+amountMoney+" by cash");
    }
}

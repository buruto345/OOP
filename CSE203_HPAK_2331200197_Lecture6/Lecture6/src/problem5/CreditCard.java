package problem5;

public class CreditCard implements PaymentMethod{
    @Override
    public void pay(int amountMoney) {
        System.out.println("Pay "+amountMoney+" by creadit Card");
    }
}

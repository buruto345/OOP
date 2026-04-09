package problem8;

public class COD implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Payment method is COD");

    }

}
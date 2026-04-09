package problem4;

public class CashPayment implements PaymentStartegy{
    @Override
    public void pay(double amount) {
       System.out.println("Paid: $"+amount+" using cash");
    }
}

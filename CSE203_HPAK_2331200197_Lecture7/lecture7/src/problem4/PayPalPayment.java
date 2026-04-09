package problem4;

public class PayPalPayment implements PaymentStartegy{
    @Override
    public void pay(double amount) {
       System.out.println("Paid: $"+amount+" using Pay Pal");
    }
}

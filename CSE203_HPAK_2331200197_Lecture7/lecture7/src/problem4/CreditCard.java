package problem4;

public class CreditCard implements PaymentStartegy{

    @Override
    public void pay(double amount) {
       System.out.println("Paid: $"+amount+" using credit card");
    }
    
}

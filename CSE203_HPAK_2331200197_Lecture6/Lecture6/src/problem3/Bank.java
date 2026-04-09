package problem3;

public class Bank implements ICreditCardPayment, IPayPalPayment{

    @Override
    public void creditPayment() {
        System.out.println("Use credit payment");
        
    }

    @Override
    public void payPalPayment() {
        System.out.println("Use PayPal payment");
    }
    
}

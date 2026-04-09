package problem3;

public class App {
    public static void main(String[] args) {
        System.out.println("Bank Payment");
        Bank bank = new Bank();
        bank.creditPayment();
        bank.payPalPayment();
        System.out.println();
        
        System.out.println("Shopee Payment");
        Shopee shopee = new Shopee();
        shopee.creditPayment();
        System.out.println();

        System.out.println("MoMo Payment");
        MoMo momo = new MoMo();
        momo.payPalPayment();
    }
}

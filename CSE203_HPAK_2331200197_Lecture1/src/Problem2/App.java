package Problem2;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Customer customer = new Customer("Kiet", "Thanh Pho Ho Chi Minh", 12345);
        System.out.println("Name: "+customer.getName()+" address: "+customer.getAddress()+" phone number: "+customer.getPhoneNumber());
        CakeOder order = new CakeOder("abc", 5, LocalDate.parse("2026-02-14"));
        System.out.println("type cake: "+ order.getTypeCake()+" number tier: "+order.getNumberTier()+" date :"+order.getEvenDate());
        PriceQuote quote = new PriceQuote(300, 500, 100);
        System.out.println(quote.calculateTotal()); 
    }
}

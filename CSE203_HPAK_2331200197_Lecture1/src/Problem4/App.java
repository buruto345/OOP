package Problem4;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Customer customer = new Customer("Kiet", "Thanh Pho Ho Chi Minh", 12345);
        System.out.println("Name: "+customer.getName()+" address: "+customer.getAddress()+" phone number: "+customer.getPhoneNumber());
        Order order = new Order("Family", 5 , LocalDate.parse("2026-11-21"));
        System.out.println("type session: "+order.getTypeSession()+" session duration: "+order.getSessionDuration()+" date : "+order.getDate());
        BookingConfirmation confirmation = new BookingConfirmation(5000, 500);
        System.out.println(confirmation.calculatePayment());
    }
}

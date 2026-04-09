package problem8;

public class App {
    
    public static void main(String[] args) {
        
        Customer customer = new Customer("09678", "Nguyen Van A", "a@gmail.com", "0909");

       
        Order order = new Order();
        order.setId("ORD001");
        order.setC(customer);
        order.addMenuItem(new MenuItem("1", "Pho", 50000, "Pho bo", 10), 2);
        order.addMenuItem(new MenuItem("2", "Com", 30000, "Com suon",  5), 1);
       

        
        OrderService service = new OrderService();
        service.setDiscount(new FixedDiscount(10));       
        service.setPayment(new CreditCard("1234-5678"));  
        service.setDelivery(new BikeDelivery());           

        
        service.process(order);
    }
}

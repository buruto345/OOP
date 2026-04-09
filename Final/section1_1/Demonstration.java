package section1_1;

import java.time.LocalDate;
import java.util.ArrayList;

public class Demonstration {

    public static void main(String[] args) {
        Customer customer1 = new Customer("Customer ID 1", "Customer Name 1", "0123xxx789");
        Customer customer2 = new Customer("Customer ID 2", "Customer Name 2", "0123---zzz");

        System.out.println("=== Customers Created ===");
        System.out.println(customer1);
        System.out.println(customer2);

        Order order1 = new Order(customer1, LocalDate.now());
        Order order2 = new Order(customer2, LocalDate.now());

        order1.addProduct("medicine", "Med Brand 1.1", "Med License 1",
                          20.5, "Lot 1", null);

        order1.addProduct("medicine", "Med Brand 1.2", "Med License 1",
                          35.5, "Lot 1", null);

        order1.addProduct("toy", "Toy Brand 1", "Toy License 1",
                          21.1, null, "Vietnam");

        order2.addProduct("medicine", "Med Brand 2.1", "Med License 2",
                          69.9, "Lot 2", null);

        order2.addProduct("toy", "Toy Brand 2", "Toy License 2",
                          22.5, null, "Laos");

        OrderingService orderingService = new OrderingService(
                new ArrayList<>(), new ArrayList<>()
        );

        orderingService.addCustomer(customer1);
        orderingService.addCustomer(customer2);
        orderingService.addOrder(order1);
        orderingService.addOrder(order2);

        orderingService.printAllOrders();
    }
}

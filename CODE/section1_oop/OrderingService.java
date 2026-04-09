package section1_oop;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderingService {
    private final List<Customer> customers;
    private final List<Order> orders;

    public OrderingService() {
        customers = new ArrayList<>();
        orders = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void orderProducts(Customer customer, List<AProduct> products) {
        Order order = new Order(customer, LocalDate.now());
        for (AProduct product : products) {
            order.addProduct(product);
        }
        addOrder(order);
    }

    public void printAllOrders() {
        System.out.println("===== ALL ORDERS =====");
        for (int i = 0; i < orders.size(); i++) {
            System.out.println("Order " + (i + 1));
            orders.get(i).generateReceipt();
            System.out.println();
        }
    }
}

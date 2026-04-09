package section1;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private List<Order> orders;
    private List<Customer> customers;

    public OrderService() {
        orders = new ArrayList<>();
        customers = new ArrayList<>();
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void printAllOrders() {
        for (Order order : orders) {
            System.out.println(order.generateReceipt());
        }
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void orderProducts(Customer customer, Order order) {
        orders.add(order);
        System.out.println(order.generateReceipt());
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }
}

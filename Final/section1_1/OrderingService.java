package section1_1;


import java.util.List;

public class OrderingService {

    private List<Customer> customers;
    private List<Order> orders;

    public OrderingService(List<Customer> customers, List<Order> orders) {
        this.customers = customers;
        this.orders = orders;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

 
    public void orderProducts(Customer customer, Order order) {
        orders.add(order);
        order.generateReceipt();
    }

    public void printAllOrders() {
        for (Order order : orders) {
            order.generateReceipt();
        }
    }

    public List<Customer> getCustomers() { return customers; }
    public List<Order> getOrders()       { return orders; }
}

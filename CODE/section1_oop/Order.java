package section1_oop;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<AProduct> products;
    private final Customer customer;
    private final LocalDate orderedDate;

    public Order(Customer customer, LocalDate orderedDate) {
        this.customer = customer;
        this.orderedDate = orderedDate;
        this.products = new ArrayList<>();
    }

    public void addProduct(String productType, String name, String license, double price, String lotNumber,
            String manufacturedCountry) {
        AProduct product = ProductFactory.createProduct(productType, name, license, price, lotNumber,
                manufacturedCountry);
        products.add(product);
    }

    public void addProduct(AProduct product) {
        products.add(product);
    }

    public List<AProduct> getProducts() {
        return products;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getOrderedDate() {
        return orderedDate;
    }

    public double getTotalPrice() {
        double total = 0;
        for (AProduct product : products) {
            total += product.calculateCost();
        }
        return total;
    }

    public void generateReceipt() {
        System.out.println("Customer information: " + customer.getName() + " (" + customer.getPhoneNumber() + ")");
        System.out.println("Ordered date: " + orderedDate);
        System.out.println("Total product number: " + products.size());
        System.out.println("Products:");
        for (AProduct product : products) {
            System.out.printf("- %s | base price: %.2f | calculated cost: %.2f%n", product, product.getPrice(),
                    product.calculateCost());
        }
        System.out.printf("Total price: %.2f%n", getTotalPrice());
    }
}

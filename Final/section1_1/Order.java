package section1_1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<AProduct> products;   
    private Customer customer;         
    private LocalDate orderedDate;

    public Order(Customer customer, LocalDate orderedDate) {
        this.customer = customer;
        this.orderedDate = orderedDate;
        this.products = new ArrayList<>();
    }

    public void addProduct(String productType, String brand, 
                            String license,
                           Double price, String lotNumber, 
                           String manufacturedCountry) {

        AProduct product = ProductFactory.createProduct(productType, brand, license, 
        price, lotNumber, manufacturedCountry);
        products.add(product);
    }

    public Double getTotalPrice() {
        double total = 0.0;
        for (AProduct p : products) {
            total += p.calculateCost();
        }
        return total;
    }

    public void generateReceipt() {
        System.out.println("Customer    : " + customer.getName()
                           + " (" + customer.getPhoneNumber() + ")");
        System.out.println("Total items : " + products.size());
        System.out.println("Ordered day : " + orderedDate);
        System.out.println("Products:");
        for (AProduct p : products) {
            System.out.println("  - " + p + " Cost: " + Math.round(p.calculateCost()*100.0)/100.0);
        }
        System.out.printf("Total price : %.2f%n", getTotalPrice());
    }

    public List<AProduct> getProducts()      { return products; }
    public Customer getCustomer()            { return customer; }
    public LocalDate getOrderedDate()        { return orderedDate; }
    public void setCustomer(Customer c)      { this.customer = c; }
    public void setOrderedDate(LocalDate d)  { this.orderedDate = d; }
}

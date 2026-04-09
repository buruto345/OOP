package section1;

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
        products = new ArrayList<>();
    }

    public List<AProduct> getOrders() {
        return products;
    }

    public void setOrders(List<AProduct> products) {
        this.products = products;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void addProduct(String productType, String brand, String license,
            Double price, String lotNumber, String manufacturedCountry) {
        // Lấy factory của Product trong map registry        
        ProductFactory factory = ProductFactoryRegister.get(productType);

        // Dùng factory để tạo Product
        AProduct product = factory.getProduct(brand, license, price, lotNumber, manufacturedCountry);
        products.add(product);
    }

    public List<AProduct> getProducts() {
        return products;
    }

    public void setProducts(List<AProduct> products) {
        this.products = products;
    }

    public LocalDate getOrderedDate() {
        return orderedDate;
    }

    public void setOrderedDate(LocalDate orderedDate) {
        this.orderedDate = orderedDate;
    }

    public double getTotalPrice() {
        double total = 0;
        for (AProduct aProduct : products) {
            total += aProduct.getPrice();
        }
        return total;
    }

    public String printProduct() {
        StringBuilder sb = new StringBuilder();
        for (AProduct aProduct : products) {
            sb.append(aProduct.toString()).append(" ")
                    .append(aProduct.getPrice())
                    .append(" ")
                    .append(Math.round(aProduct.calculateCost() * 100.0) / 100.0).append("\n");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public String generateReceipt() {
        return customer.getName() + " " + "(" + customer.getPhoneNumber() + ")"
                + "\n" + printProduct()
                + "\n" + "Products: " + products.size()
                + "\n" + "Order Date: " + orderedDate
                + "\n" + "Total Price: " + Math.round(getTotalPrice() * 100.0) / 100.0;
    }

}

package Problem8;

public class App {
    public static void main(String[] args) {
        PreferredCustomer customer = new PreferredCustomer("Kiet", "HCM", "097658", "4537", 1000);
        customer.getDiscound();
        System.out.println(customer);
    }
}

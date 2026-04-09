package Problem7;

public class App {
    public static void main(String[] args) {
        // Case 1: Hợp lệ
        try {
            Customer customer = new Customer("Kiet", "HCM", "097685", "12345");
            customer.checkCustomerWish("yes");
            System.out.println("Case 1 thành công: " + customer);
        } catch (IllegalArgumentException e) {
            System.out.println("Case 1 lỗi: " + e.getMessage());
        }

        // Case 2: Sai định dạng
        try {
            Customer customer1 = new Customer("Kiet", "HCM", "097685", "12345");
            customer1.checkCustomerWish("hello");
        } catch (IllegalArgumentException e) {
            System.out.println("Case 2 lỗi: " + e.getMessage()); 
        }

        // Case 3: Null
        try {
            Customer customer2 = new Customer("Kiet", "HCM", "097685", "12345");
            customer2.checkCustomerWish(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Case 3 lỗi: " + e.getMessage());
        }
    }
}

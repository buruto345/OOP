package Problem1;

public class App {
    public static void main(String[] args) {
        Customer customer = new Customer("Kiet", "Thanh Pho Ho Chi Minh", 12345);
        System.out.println("Name: "+customer.getName()+" address: "+customer.getAddress()+" phone number: "+customer.getPhoneNumber());
        Pet pet = new Pet("feminine", 2, 5);
        System.out.println("breed: "+pet.getBreed()+" age: "+ pet.getAge()+" weight "+pet.getWeight());
        Service service = new Service(300, 100);
        System.out.println(service.calculatePayment());
    }
}

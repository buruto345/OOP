package Problem3;

public class App {
    public static void main(String[] args) {
        Customer customer = new Customer("Kiet", "Thanh Pho Ho Chi Minh", 12345);
        System.out.println("Name: "+customer.getName()+" address: "+customer.getAddress()+" license number: "+customer.getLicenseNumber());
        CarOrder order = new CarOrder("Ferari", "Hurrican", 5, 20);
        System.out.println("brand: "+order.getBrand()+" model: "+order.getModel()+" rental period: "+order.getRentalPeriod()+" mileage limit: "+order.getMileageLimit());
        RentalAgreement agreement = new RentalAgreement(500, 200);
        System.out.println(agreement.calculatePayment());
    }
}

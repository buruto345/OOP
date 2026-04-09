package Problem5;

public class App {
    public static void main(String[] args) {
        ParkedCar car1 = new ParkedCar("Toyota", "Camry", "ABC123", "AABB123", 120);
        ParkingMeter meter1 = new ParkingMeter(60);
        PoliceOfficer officer1 = new PoliceOfficer("John Doe", "OFF123");
        ParkingTicket ticket1 = new ParkingTicket(car1, meter1, officer1);
        OfficeSystem officeSystem = new OfficeSystem(ticket1);
        officeSystem.addTicket(ticket1);

        ParkedCar car2 = new ParkedCar("Ferary", "F40", "AB123", "ACCDD102", 150);
        ParkingMeter meter2 = new ParkingMeter(60);
        PoliceOfficer officer2 = new PoliceOfficer("Jane Smith", "OFF456");
        ParkingTicket ticket2 = new ParkingTicket(car2, meter2, officer2);
        OfficeSystem officeSystem2 = new OfficeSystem(ticket2);
        officeSystem2.addTicket(ticket2);
        System.out.println(officeSystem);
    }
}

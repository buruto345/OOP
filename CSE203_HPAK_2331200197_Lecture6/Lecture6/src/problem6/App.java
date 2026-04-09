package problem6;

public class App {
    public static void main(String[] args) {
        IDrivable car = new Car();
        car.dirve();
        ((Car) car).carryPassenger();
        
        IDrivable truck = new Truck();
        truck.dirve();
        ((Truck) truck).carryCargo();

        IDrivable plane = new Plane();
        plane.dirve();
        ((Plane) plane).carryCargo();
        ((Plane) plane).carryPassenger();
        
    }
}

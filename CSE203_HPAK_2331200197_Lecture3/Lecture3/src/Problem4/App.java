package Problem4;

public class App {
    public static void main(String[] args) {
        Car car = new Car(0, 0);
        FuelGauge fuelGauge = new FuelGauge(car);
        Odometer odometer = new Odometer(car);
        CarInstrument carInstrument = new CarInstrument(fuelGauge, odometer);
        carInstrument.simulation(10);
        
    }
}

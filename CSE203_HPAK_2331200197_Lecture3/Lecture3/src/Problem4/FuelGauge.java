package Problem4;

public class FuelGauge {
    private int MAX_FUELHOLDING = 15;
    private int BURNING_VALUE = 1;
    private int PUTTING_VALUE = 1;
    private Car car;

    public FuelGauge(Car car) {
        this.car = car;
    }

    public void burningFuel() {
        this.car.fuel -= BURNING_VALUE;
    }

    public void puttiingFuel() {
        if (this.car.fuel < MAX_FUELHOLDING) {
            this.car.fuel += PUTTING_VALUE;
        }
    }

    public int getFuel () {
        return this.car.fuel;
    }

    @Override
    public String toString() {
        return "Current FuelGauge: " + getFuel();
    }
    

}

package Problem4;

public class Car {
    protected int fuel;
    protected int mileage;
    public Car(int fuel, int mileage) {
        this.fuel = fuel;
        this.mileage = mileage;
    }
    public int getFuel() {
        return fuel;
    }
    public void setFuel(int fuel) {
        this.fuel = fuel;
    }
    public int getMileage() {
        return mileage;
    }
    public void setMileage(int mileage) {
        this.mileage = mileage;
    }
    
}

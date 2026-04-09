package Problem4;

public class Odometer{
    private int MAX_MILEAGE = 999_999;
    private int INCREMENT_VALUE = 1;
    private Car car;
    public Odometer(Car car) {
        this.car = car;
    }
    public void incresementMileage () {
        if (this.car.mileage>=MAX_MILEAGE) {
            this.car.mileage=0;
        }
        this.car.mileage += INCREMENT_VALUE;
    }
    public int getMileage () {
        return this.car.mileage;
    }
    
    @Override
    public String toString() {
        return "Current Mileage: " + getMileage();
    }
    

}

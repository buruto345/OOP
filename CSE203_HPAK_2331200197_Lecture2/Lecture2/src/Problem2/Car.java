package Problem2;

public class Car {
    private int yearModel;
    private String make;
    private int speed;
    private static final int SPEED_VALUE = 5;
    public Car(int yearModel, String make) {
        this.yearModel = yearModel;
        this.make = make;
    }
    
    public Car() {
        this.speed = 0;
    }

    public int getYearModel() {
        return yearModel;
    }
    public String getMake() {
        return make;
    }
    public int getSpeed() {
        return speed;
    }
    public int accerlerarte () {
        return this.speed += SPEED_VALUE;
    }
    public int brake() {
        return this.speed -= SPEED_VALUE;
    }
    @Override
    public String toString() {
        return "Car [speed=" + this.speed + "]";
    }
    
 }

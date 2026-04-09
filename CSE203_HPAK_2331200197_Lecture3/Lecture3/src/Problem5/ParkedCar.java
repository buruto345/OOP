package Problem5;

public class ParkedCar extends Car {
    private int minutesParked;

    public ParkedCar(String make, String model, String color, String licenseNumber, int minutesParked) {
        super(make, model, color, licenseNumber);
        this.minutesParked = minutesParked;
    }

    public int getMinutesParked() {
        return minutesParked;
    }

    public void setMinutesParked(int minutesParked) {
        this.minutesParked = minutesParked;
    }
    
}

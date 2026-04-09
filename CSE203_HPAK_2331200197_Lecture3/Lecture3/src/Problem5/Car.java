package Problem5;

public class Car {
    private String make;
    private String model;
    private String color;
    private String licenseNumber;

    public Car(String make, String model, String color, String licenseNumber) {
        this.make = make;
        this.model = model;
        this.color = color;
        this.licenseNumber = licenseNumber;
    }

    
    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    @Override
    public String toString() {
        return "Make: " + make + " Model: " + model + " Color: " + color + " License Number: " + licenseNumber;
    }
}
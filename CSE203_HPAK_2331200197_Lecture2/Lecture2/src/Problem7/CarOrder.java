package Problem7;

public class CarOrder {
    private String brand;
    private String model;
    private int rentalPeriod;
    private int mileageLimit;
    public CarOrder(String brand, String model, int rentalPeriod, int mileageLimit) {
        this.brand = brand;
        this.model = model;
        this.rentalPeriod = rentalPeriod;
        this.mileageLimit = mileageLimit;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public int getRentalPeriod() {
        return rentalPeriod;
    }
    public void setRentalPeriod(int rentalPeriod) {
        this.rentalPeriod = rentalPeriod;
    }
    public int getMileageLimit() {
        return mileageLimit;
    }
    public void setMileageLimit(int mileageLimit) {
        this.mileageLimit = mileageLimit;
    }
    
}

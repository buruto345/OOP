package section1;

public abstract class AProduct {
    private String license;
    private String brand;
    private double price;

    public AProduct(String license, String brand, double price) {
        this.license = license;
        this.brand = brand;
        this.price = price;
    }

    public String getLicense() {
        return license;
    }

    public void setLicense(String license) {
        this.license = license;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract double calculateCost();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " - " + brand + "(" + license + ")";
    }

}
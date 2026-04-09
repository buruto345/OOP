package section1_1;

public abstract class AProduct {

    private String license;
    private String brand;
    private Double price;

    public AProduct(String license, String brand, Double price) {
        this.license = license;
        this.brand = brand;
        this.price = price;
    }

    public abstract Double calculateCost();

    public String getLicense() { return license; }
    public String getBrand()   { return brand; }
    public Double getPrice()   { return price; }

    public void setLicense(String license) { this.license = license; }
    public void setBrand(String brand)     { this.brand = brand; }
    public void setPrice(Double price)     { this.price = price; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " - " + brand + " (" + license + ")";
    }
}

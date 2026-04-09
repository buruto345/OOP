package section1_oop;

public abstract class AProduct {
    private String name;
    private String license;
    private double price;

    public AProduct(String name, String license, double price) {
        this.name = name;
        this.license = license;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLicense() {
        return license;
    }

    public void setLicense(String license) {
        this.license = license;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract Double calculateCost();

    @Override
    public String toString() {
        return String.format("%s - %s (%s)", getClass().getSimpleName(), name, license);
    }
}

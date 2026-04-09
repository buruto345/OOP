package section1_1;

public class Toy extends AProduct {

    private String manufacturedCountry;

    public Toy(String license, String brand, Double price, String manufacturedCountry) {
        super(license, brand, price);
        this.manufacturedCountry = manufacturedCountry;
    }

    @Override
    public Double calculateCost() {
        return getPrice() * 0.08;
    }

    public String getManufacturedCountry()               { return manufacturedCountry; }
    public void setManufacturedCountry(String country)   { this.manufacturedCountry = country; }

    @Override
    public String toString() {
        return getBrand() + ": " + getPrice() + " - " + getLicense();
    }
}

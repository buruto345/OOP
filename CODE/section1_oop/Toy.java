package section1_oop;

public class Toy extends AProduct {
    private String manufacturedCountry;

    public Toy(String name, String license, double price, String manufacturedCountry) {
        super(name, license, price);
        this.manufacturedCountry = manufacturedCountry;
    }

    public String getManufacturedCountry() {
        return manufacturedCountry;
    }

    public void setManufacturedCountry(String manufacturedCountry) {
        this.manufacturedCountry = manufacturedCountry;
    }

    @Override
    public Double calculateCost() {
        return getPrice() * 1.08;
    }
}

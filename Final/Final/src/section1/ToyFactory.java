package section1;

public class ToyFactory extends ProductFactory{
    @Override
    public AProduct getProduct(String brand, String license, Double price,
                           String lotNumber, String manufacturedCountry) {
        return new Toy(license, brand, price, manufacturedCountry);
    }
}

package section1;

public abstract class ProductFactory {
    public abstract AProduct getProduct(String brand, String license,
                    Double price, String lotNumber,
                    String manufacturedCountry);
}

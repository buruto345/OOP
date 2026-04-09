package section1_oop;

public class ProductFactory {
    public static AProduct createProduct(String productType, String name, String license, double price,
            String lotNumber, String manufacturedCountry) {
        if ("medicine".equalsIgnoreCase(productType)) {
            return new Medicine(name, license, price, lotNumber);
        }

        if ("toy".equalsIgnoreCase(productType)) {
            return new Toy(name, license, price, manufacturedCountry);
        }

        throw new IllegalArgumentException("Unsupported product type: " + productType);
    }
}

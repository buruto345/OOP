package section1_1;

public class ProductFactory {
    public static AProduct createProduct(String productType, String brand, String license, double price,
            String lotNumber, String manufacturedCountry){
        if (productType.equals("medicine")) {
            return new Medicine(license, brand, price, lotNumber);
        } else if (productType.equals("toy")) {
            return new Toy(license, lotNumber, price, manufacturedCountry);
        } 
        return null;
    }
}

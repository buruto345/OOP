package section1;

public class MedicineFactory extends ProductFactory{
    @Override
    public AProduct getProduct(String brand, String license, Double price,
                           String lotNumber, String manufacturedCountry) {
        return new Medicine(license, brand, price, lotNumber);
    }
}

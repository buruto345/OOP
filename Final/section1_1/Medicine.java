package section1_1;

public class Medicine extends AProduct {

    private String lotNumber;

    public Medicine(String license, String brand, Double price, String lotNumber) {
        super(license, brand, price);
        this.lotNumber = lotNumber;
    }

    @Override
    public Double calculateCost() {
        return getPrice() * 0.10;
    }

    public String getLotNumber()            { return lotNumber; }
    public void setLotNumber(String lot)    { this.lotNumber = lot; }

    @Override
    public String toString() {
        return getBrand() + ": " + getPrice() + " - " + getLicense();
    }
}

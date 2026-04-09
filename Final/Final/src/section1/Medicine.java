package section1;

public class Medicine extends AProduct {
    private String lotNumber;

    public Medicine(String license, String brand, double price, String lotNumber) {
        super(license, brand, price);
        this.lotNumber = lotNumber;
    }

    public String getLotNumber() {
        return lotNumber;
    }

    public void setLotNumber(String lotNumber) {
        this.lotNumber = lotNumber;
    }

    @Override
    public double calculateCost() {
        return getPrice() * 0.1;
    }

    @Override
    public String toString() {
        return getBrand() + ": " + getPrice() + " - " + getLicense();
    }

}

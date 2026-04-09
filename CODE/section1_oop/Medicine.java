package section1_oop;

public class Medicine extends AProduct {
    private String lotNumber;

    public Medicine(String name, String license, double price, String lotNumber) {
        super(name, license, price);
        this.lotNumber = lotNumber;
    }

    public String getLotNumber() {
        return lotNumber;
    }

    public void setLotNumber(String lotNumber) {
        this.lotNumber = lotNumber;
    }

    @Override
    public Double calculateCost() {
        return getPrice() * 1.10;
    }
}

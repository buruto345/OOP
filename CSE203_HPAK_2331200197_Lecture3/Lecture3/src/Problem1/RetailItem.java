package Problem1;

public class RetailItem {
    private String dicription;
    private int unitOnHand;
    private double price;
    public RetailItem(String dicription, int unitOnHand, double price) {
        this.dicription = dicription;
        this.unitOnHand = unitOnHand;
        this.price = price;
    }
    public String getDicription() {
        return dicription;
    }
    public void setDicription(String dicription) {
        this.dicription = dicription;
    }
    public int getUnitOnHand() {
        return unitOnHand;
    }
    public void setUnitOnHand(int unitOnHand) {
        this.unitOnHand = unitOnHand;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    @Override
    public String toString() {
        return getDicription() + " " + getUnitOnHand()
                + " " + getPrice();
    }
    
}
package Problem5;

public class ParkingMeter {
    private int purchasedTime;

    public ParkingMeter(int purchasedTime) {
        this.purchasedTime = purchasedTime;
    }

    public int getPurchasedTime() {
        return purchasedTime;
    }

    @Override
    public String toString() {
        return "PurchasedTime " + purchasedTime + " minutes";
    }
    
}

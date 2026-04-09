package problem5;

public class Item {
    private int unitOnHand;
    private int amountOrder;
    private int price;
    public Item(int unitOnHand, int amountOrder, int price) {
        this.unitOnHand = unitOnHand;
        this.amountOrder = amountOrder;
        this.price = price;
    }
    public int getUnitOnHand() {
        return unitOnHand;
    }
    public void setUnitOnHand(int unitOnHand) {
        this.unitOnHand = unitOnHand;
    }
    public int getAmountOrder() {
        return amountOrder;
    }
    public void setAmountOrder(int amountOrder) {
        this.amountOrder = amountOrder;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public int getSubTotal() {
        return this.price * this.amountOrder;
    }
    
}

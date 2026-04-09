package Problem2;
import java.util.ArrayList;
import java.util.List;
import Problem1.*;
public class CashRegister {
    private RetailItem item;
    private int quantity; 
    private double total;
    private List<RetailItem> itemList;
    private static final double TAX_RATE = 0.06;
    public CashRegister(int quantity) {
        this.itemList = new ArrayList<>();
        this.quantity = quantity;
        this.item = null;
    }
    public RetailItem getItem() {
        return item;
    }
    public void setItem(RetailItem item) {
        this.item = item;
    }
    public double getTotal (String targetDicription) {
        double targetPrice = 0;
        for (RetailItem retailItem : itemList) {
            if (retailItem.getDicription().equals(targetDicription)) {
                targetPrice = retailItem.getPrice();
            }
        }
        return this.total = targetPrice*quantity;
    }
    public void addItem (RetailItem targetItem) {
        this.itemList.add(targetItem);
    }
    public double getTax () {
        return this.total*TAX_RATE;
    }
     public double getSubTotal() {
        return this.total+getTax();
    }
     @Override
     public String toString() {
        return "CashRegister SubTotal " + getSubTotal();
     }
    
    
}

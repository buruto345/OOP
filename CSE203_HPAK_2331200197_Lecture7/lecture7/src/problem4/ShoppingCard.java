package problem4;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCard {
    private PaymentStartegy payment;
    private List<ShoppingItem> items;
    public ShoppingCard() {
        items = new ArrayList<>();
    }
    public void addItem(ShoppingItem item){
        items.add(item);
    }
    public void removeItem(ShoppingItem item){
        items.remove(item);
    }
    public double calcTotal(){
        double total = 0;
        for (ShoppingItem shoppingItem : items) {
            total+= shoppingItem.getCost();
        }
        return total;
    }
    public void setPayStrategy(PaymentStartegy payment){
        this.payment = payment;
    }
    public void pay(){
        double total = calcTotal();
        System.out.println("Total: $"+ total);
        this.payment.pay(total);
    }
}

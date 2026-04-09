package Problem2;

import Problem1.RetailItem;

public class App {
    public static void main(String[] args) {
        RetailItem item1 = new RetailItem("Item #1: Jacket", 12, 59.95);
        RetailItem item2 = new RetailItem("Item #2: Designer Jeans", 40, 34.95);
        RetailItem item3 = new RetailItem("Item #3: Shirt", 20, 24.95);
        CashRegister cashRegister = new CashRegister(10);
        
        cashRegister.addItem(item1);
        cashRegister.addItem(item2);
        cashRegister.addItem(item3);
        
        cashRegister.getTotal(item1.getDicription());
        cashRegister.getSubTotal();
        System.out.println(cashRegister);
    }
}

package problem4;

public class App {
    public static void main(String[] args) {
        ShoppingItem it1 = new ShoppingItem("Shirt", 2);
        ShoppingItem it2 = new ShoppingItem("Skirt", 3);
        ShoppingItem it3 = new ShoppingItem("Jean", 5);

        ShoppingCard card = new ShoppingCard();
        card.addItem(it1);
        card.addItem(it2);
        card.addItem(it3);
        
        card.setPayStrategy(new CreditCard());
        card.pay();

    }
}

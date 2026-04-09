package Problem6;
import Tax.Tax;
public class PriceQuote {
    private int ingredientCost;
    private int laborCharge;
    private int delivery;
    private double totalCost;
    
    public PriceQuote(int ingredientCost, int laborCharge, int delivery) {
        this.ingredientCost = ingredientCost;
        this.laborCharge = laborCharge;
        this.delivery = delivery;
        calculateTotal();
    }

    public double calculateTotal () {
        double tax = (this.ingredientCost + this.delivery + this.laborCharge) * Tax.TAX_RATE;
        this.totalCost = this.ingredientCost + this.delivery + this.laborCharge + tax;
        return this.totalCost;
    }

    public int getIngredientCost() {
        return ingredientCost;
    }

    public void setIngredientCost(int ingredientCost) {
        this.ingredientCost = ingredientCost;
        calculateTotal();
    }

    public int getLaborCharge() {
        return laborCharge;
    }

    public void setLaborCharge(int laborCharge) {
        this.laborCharge = laborCharge;
        calculateTotal();
    }

    public int getDelivery() {
        return delivery;
    }

    public void setDelivery(int delivery) {
        this.delivery = delivery;
        calculateTotal();
    }
}

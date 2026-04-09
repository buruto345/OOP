package problem8;

public class FixedDiscount implements Discount {
    private int discountAmount;
    
    public FixedDiscount(int discountAmount) {
        this.discountAmount = discountAmount;
    }

    public int getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(int discountAmount) {
        this.discountAmount = discountAmount;
    }

    @Override
    public double execute(double amount) {

        return amount - getDiscountAmount();
    }

}

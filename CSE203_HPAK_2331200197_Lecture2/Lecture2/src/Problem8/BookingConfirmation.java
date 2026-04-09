package Problem8;
import Tax.Tax;
public class BookingConfirmation {
    private int baseSessionFee;
    private int editingCharge;
    private double totalCost;
    public BookingConfirmation(int baseSessionFee, int editingCharge) {
        this.baseSessionFee = baseSessionFee;
        this.editingCharge = editingCharge;
    }
    public double calculatePayment () {
        double amountTax = (this.baseSessionFee + this.editingCharge)*Tax.TAX_RATE;
        this.totalCost = this.baseSessionFee + this.editingCharge + amountTax;
        return this.totalCost;
    }
    public int getBaseSessionFee() {
        return baseSessionFee;
    }
    public void setBaseSessionFee(int baseSessionFee) {
        this.baseSessionFee = baseSessionFee;
        calculatePayment();
    }
    public int getEditingCharge() {
        return editingCharge;
    }
    public void setEditingCharge(int editingCharge) {
        this.editingCharge = editingCharge;
        calculatePayment();
    }
}

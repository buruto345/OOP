package Problem3;
import Tax.Tax;
public class RentalAgreement {
    private int rentalBaseFee;
    private int mileageFees;
    private double totalCost;
    public RentalAgreement(int rentalBaseFee, int mileageFees) {
        this.rentalBaseFee = rentalBaseFee;
        this.mileageFees = mileageFees;
    }

    public double calculatePayment () {
        double amountTax = (this.mileageFees + this.rentalBaseFee)*Tax.TAX_RATE;
        this.totalCost = this.mileageFees + this.rentalBaseFee + amountTax;
        return this.totalCost;
    }

    public int getRentalBaseFee() {
        return rentalBaseFee;
    }

    public void setRentalBaseFee(int rentalBaseFee) {
        this.rentalBaseFee = rentalBaseFee;
        calculatePayment();
    }

    public int getMileageFees() {
        return mileageFees;
    }

    public void setMileageFees(int mileageFees) {
        this.mileageFees = mileageFees;
        calculatePayment();
    }
}

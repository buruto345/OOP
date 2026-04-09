package Problem5;

import Tax.Tax;

public class Service {
    private int groomingCost;
    private int careCharges;
    private double totalCostAfterTax;
    public Service(int groomingCost, int careCharges) {
        this.groomingCost = groomingCost;
        this.careCharges = careCharges;
        calculatePayment();     // để tính Payment khi truyền vào lần đầu tiên mà không thông qua get
    }
    public double calculatePayment() { 
        double amountTax = (this.groomingCost + this.careCharges)*Tax.TAX_RATE;
        this.totalCostAfterTax = this.groomingCost + this.careCharges + amountTax;
        return this.totalCostAfterTax;
    }
    public int getGroomingCost() {
        return groomingCost;
    }
    public void setGroomingCost(int groomingCost) {
        this.groomingCost = groomingCost;
        calculatePayment();  // mỗi lần set lấy giá trị mới phải tính lại payment
    }
    public int getCarCharges() {
        return careCharges;
    }
    public void setCareCharges(int careCharges) {
        this.careCharges = careCharges;
        calculatePayment(); // mỗi lần set lấy giá trị mới phải tính lại payment
    }
    
}

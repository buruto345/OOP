package problem2;

public class FullTimeEmployee extends Employee {
    private double payment;
    
    public FullTimeEmployee(double payment) {
        this.payment = payment;
    }

    @Override
    public double calcPay() {
        return this.payment;
    }

    @Override
    public String toString() {
        return "Salary FullTimeEmployee " + calcPay();
    }

    
    
}

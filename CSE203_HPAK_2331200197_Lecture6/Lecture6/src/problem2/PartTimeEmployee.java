package problem2;

public class PartTimeEmployee extends Employee{
    private double hourWorking;
    private double hourRate;
    
    public PartTimeEmployee(double hourWorking, double hourRate) {
        this.hourWorking = hourWorking;
        this.hourRate = hourRate;
    }

    @Override
    public double calcPay() {
        return hourWorking * hourRate;
    }

    @Override
    public String toString() {
        return "PartTimeEmployee Salary " + calcPay();
    }

    
    
}

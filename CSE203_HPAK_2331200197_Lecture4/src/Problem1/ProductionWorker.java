package Problem1;

import java.time.LocalDate;

public class ProductionWorker extends Employee {
    private int shift;
    private double payRate;

    public ProductionWorker(String name, String employeeNumber, LocalDate hireDate, int shift, double payRate) {
        super(name, employeeNumber, hireDate);
        this.shift = shift;
        this.payRate = payRate;
    }

    public int getShift() {
        return shift;
    }

    public void setShift(int shift) {
        this.shift = shift;
    }

    public double getPayRate() {
        return payRate;
    }

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }

    @Override
    public String toString() {
        return "ProductionWorker: \n" + "shift: " + shift + "\n payRate: " + payRate + "\n name: " + getName()
                + "\n EmployeeNumber: " + getEmployeeNumber() +
                "\n HireDate: " + getHireDate() + "\n Is production employee: " + checkEmployee();
    }

}

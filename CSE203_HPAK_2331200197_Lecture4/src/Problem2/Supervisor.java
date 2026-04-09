package Problem2;

import java.time.LocalDate;

import Problem1.*;

public class Supervisor extends Employee {
    private int annualSalary;
    private int annualReward;
    private int productionGoal;
    private int currentProduct;

    public Supervisor(String name, String employeeNumber, LocalDate hireDate, int annualSalary, int annualReward,
            int productionGoal,
            int currentProduct) {
        super(name, employeeNumber, hireDate);
        this.annualSalary = annualSalary;
        this.annualReward = annualReward;
        this.productionGoal = productionGoal;
        this.currentProduct = currentProduct;
    }

    public int getProductionGoal() {
        return productionGoal;
    }

    public void setProductionGoal(int productionGoal) {
        this.productionGoal = productionGoal;
    }

    public int getCurrentProduct() {
        return currentProduct;
    }

    public void setCurrentProduct(int currentProduct) {
        this.currentProduct = currentProduct;
    }

    public int getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(int annualSalary) {
        this.annualSalary = annualSalary;
    }

    public int getannualReward() {
        return annualReward;
    }

    public void setannualReward(int annualReward) {
        this.annualReward = annualReward;
    }

    public int calculateReward() {
        if (this.currentProduct >= this.productionGoal) {
            return this.annualReward;
        }
        return 0;
    }

    @Override
    public String toString() {
        if (checkEmployee()) {
            return "Supervisor" + "\n AnnualSalary " + annualSalary + "\n annualReward " + calculateReward()
                    + "\n Name "
                    + getName() + "\n EmployeeNumber " + getEmployeeNumber() + "\n HireDate " + getHireDate();
        }
        return "You are not employee in the company";

    }

}

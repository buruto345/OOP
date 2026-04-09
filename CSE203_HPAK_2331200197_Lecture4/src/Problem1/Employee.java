package Problem1;

import java.time.LocalDate;

public class Employee {
    private String name;
    private String employeeNumber;
    private LocalDate hireDate;

    public Employee(String name, String employeeNumber, LocalDate hireDate) {
        this.name = name;
        this.employeeNumber = employeeNumber;
        this.hireDate = hireDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public boolean checkEmployee() {
        if (!(this.employeeNumber.length() == 5)) {
            return false;
        }
        for (int i = 0; i < 3; i++) {
            if (!(this.employeeNumber.charAt(i) >= '0') || !(this.employeeNumber.charAt(i) <= '9')) {
                return false;
            }
        }
        if (!(this.employeeNumber.charAt(4) >= 'A') || !(this.employeeNumber.charAt(4) <= 'M')) {
            return false;
        }
        return true;
    }

}

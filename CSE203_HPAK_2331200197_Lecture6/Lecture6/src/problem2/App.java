package problem2;

public class App {
    public static void main(String[] args) {
        Employee employee = new FullTimeEmployee(1000);
        employee.calcPay();
        System.out.println(employee);
        
        employee = new PartTimeEmployee(4, 3);
        employee.calcPay();
        System.out.println(employee);
    }
}

package problem3;

public class App {
    public static void main(String[] args) {
        EmployeeMap eMap = new EmployeeMap();
        Employee ep1 = new Employee(20001, "K");
        Employee ep2 = new Employee(20002, "A");
        Employee ep3 = new Employee(20003, "C");

        eMap.addEmployee(20001, ep1);
        eMap.addEmployee(20002, ep2);
        eMap.addEmployee(20003, ep3);

        eMap.searchEmploy(20001);
    }
}

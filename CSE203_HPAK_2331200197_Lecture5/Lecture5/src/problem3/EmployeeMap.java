package problem3;

import java.util.HashMap;

public class EmployeeMap {
    private HashMap<Long, Employee> employMap;

    public EmployeeMap() {
        employMap = new HashMap<>();
    }

    public void addEmployee(long id, Employee employee) {
        if (employMap.get(id) == null) {
            employMap.put(id, employee);
        }
    }

    public void searchEmploy(long id) {
        if (employMap.containsKey(id)) {
            System.out.println(employMap.get(id));
        } else {
            System.out.println("No Employee");
        }
    }

}

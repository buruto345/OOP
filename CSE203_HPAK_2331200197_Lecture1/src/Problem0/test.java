package Problem0;

public class test {
   public static void main(String[] args) {
        Employee ep1 = new Employee("Susan Meyers", 47899, "Accounting", "Vice President");
        System.out.println(ep1.getName());
        System.out.println(ep1.getIdNumber());
        System.out.println(ep1.getDepartment());
        System.out.println(ep1.getPosition());
        System.out.println();
        ep1 = new Employee("Mark Jones", 39119, "IT", "Programmer");
        System.out.println(ep1.getName());
        System.out.println(ep1.getIdNumber());
        System.out.println(ep1.getDepartment());
        System.out.println(ep1.getPosition());
        System.out.println();
        ep1 = new Employee("Joy Rogers", 81774, "Manufacturing", "Engineer");
        System.out.println(ep1.getName());
        System.out.println(ep1.getIdNumber());
        System.out.println(ep1.getDepartment());
        System.out.println(ep1.getPosition());
   }
}

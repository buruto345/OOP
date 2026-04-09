package problem3;

public class App {
    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();
        Coffee decorator = new MilkDecorator(coffee); 
        decorator = new SugarDecorator(decorator);
        decorator = new WhippedCreamDecorator(decorator);
        System.out.println(decorator.getDescription()); 
        System.out.printf("Cost: $%.2f%n", decorator.getCost());

    }
}

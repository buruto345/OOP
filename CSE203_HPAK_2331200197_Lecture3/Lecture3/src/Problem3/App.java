package Problem3;

public class App {
    public static void main(String[] args) {
        double circleArea = Area.calculateArea(2);
        System.out.println(circleArea);
        
        double rectangleArea = Area.calculateArea(6, 7);
        System.out.println(rectangleArea);
        
        double cylinderArea = Area.calculateArea(4, 4);
        System.out.println(cylinderArea);
    }
}

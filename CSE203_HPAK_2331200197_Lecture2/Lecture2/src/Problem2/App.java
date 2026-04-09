package Problem2;

public class App {
    public static void main(String[] args) {
        Car car = new Car();
        for (int i = 0; i < 5; i++) {
            car.accerlerarte();
            System.out.println(car);
        }
        System.out.println();
        for (int i = 0; i < 5; i++) {
            car.brake();
            System.out.println(car);
        } 
    }
}

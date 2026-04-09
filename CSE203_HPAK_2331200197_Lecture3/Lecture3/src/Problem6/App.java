package Problem6;

public class App {
    public static void main(String[] args) {
        Die die = new Die(6); 
        for (int i = 0; i < 5; i++) {
            die.roll();
            System.out.println("Roll " + (i + 1) + ": " + die.getValue());
        }
    }
}

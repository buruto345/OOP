package problem7;

public class App {
    public static void main(String[] args) {
        IPlugin system = new PrintPlugin();
        system.execute();

        system = new SavePlugin();
        system.execute();
    }
}

package problem7;

public class App {
    public static void main(String[] args) {
        MyList<String> list = new MyList<>();
        list.add("Apple");
        list.add("apple");
        list.add("banana");
        list.add("Banana");
        System.out.println("Smallest String "+list.smallest());
        System.out.println("Largest String "+ list.largest());
    }
}

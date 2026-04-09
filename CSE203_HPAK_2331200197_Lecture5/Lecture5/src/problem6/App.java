package problem6;
public class App {

    public static void main(String[] args) {

        // Test với Integer
        System.out.println("MyList<Integer> ");
        MyList<Integer> intList = new MyList<>();
        intList.add(5);
        intList.add(12);
        intList.add(3);
        intList.add(99);
        intList.add(7);
        System.out.println("Largest  : " + intList.largest());   
        System.out.println("Smallest : " + intList.smallest());  

        System.out.println("\n MyList<Double> ");
        MyList<Double> doubleList = new MyList<>();
        doubleList.add(4.5);
        doubleList.add(1.2);
        doubleList.add(9.8);
        doubleList.add(3.3);
        System.out.println("Largest  : " + doubleList.largest());   
        System.out.println("Smallest : " + doubleList.smallest());  

    }
}
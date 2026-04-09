package problem8;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            TestScore list = new TestScore();
            for (int i = 0; i < 3; i++) {
                int score = sc.nextInt();
                list.add(score);
            }
            list.average();
            System.out.println(list);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

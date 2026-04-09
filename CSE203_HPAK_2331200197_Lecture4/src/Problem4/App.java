package Problem4;

public class App {
    public static void main(String[] args) {
        Essay essayGrade = new Essay(20, 0, 10, 10);
        essayGrade.getGrade(essayGrade.totalPoint());
        System.out.println(essayGrade);
    }
}

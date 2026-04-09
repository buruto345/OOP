package Problem3;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        // Trường hợp nhân viên công ti
        Leader leader1 = new Leader("Kiet", "123-A", LocalDate.of(2026, 1, 5), 1, 4.5, 200, 100, 10, 2);
        System.out.println(leader1);

        // Trường hợp không phải nhân viên công ti
        Leader leader2 = new Leader("Kiet", "1B3-A", LocalDate.of(2026, 1, 5), 1, 4.5, 200, 100, 10, 2);
        System.out.println(leader2);
    }

}

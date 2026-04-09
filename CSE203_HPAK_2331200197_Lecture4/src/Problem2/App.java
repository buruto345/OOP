package Problem2;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        // đủ sản lượng => được thưởng
        Supervisor visor = new Supervisor("Kiet", "123-A", LocalDate.of(2026, 1, 29), 20000, 3000, 200, 200);
        System.out.println(visor);

        // không đủ sản lượng => không được thưởng
        Supervisor visor2 = new Supervisor("Kiet", "123-A", LocalDate.of(2026, 1, 29), 20000, 3000, 200, 100);
        System.out.println(visor2);
    }
}

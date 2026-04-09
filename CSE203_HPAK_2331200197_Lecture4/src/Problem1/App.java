package Problem1;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        // Trường hợp worker hợp lệ
        ProductionWorker worker1 = new ProductionWorker("Kiet", "123-B", LocalDate.of(2026, 1, 29), 1, 0.5);
        System.out.println(worker1);

        // Trường hợp worker không hợp lệ
        ProductionWorker worker2 = new ProductionWorker("Kiet", "A76-B", LocalDate.of(2026, 1, 29), 1, 0.5);
        System.out.println(worker2);
    }
}

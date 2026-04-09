package Problem10;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Ship ship1 = new Ship("ship 1", "2001");
        CruiseShip ship2 = new CruiseShip("ship 2", "2003", 100);
        CargoShip ship3 = new CargoShip("ship 3", "2002", 1000);
        List<Ship> ships = new ArrayList<>();
        ships.add(ship1);
        ships.add(ship2);
        ships.add(ship3);
        for (Ship ship : ships) {
            System.out.println(ship);
        }
    }
}

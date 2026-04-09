package Problem10;

public class CargoShip extends Ship {
    private int capacity;

    public CargoShip(String name, String year, int capacity) {
        super(name, year);
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "CargoShip capcity " + capacity + " Name" + getName();
    }

    
}

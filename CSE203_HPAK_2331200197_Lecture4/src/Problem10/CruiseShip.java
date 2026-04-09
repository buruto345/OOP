package Problem10;

public class CruiseShip extends Ship {
    private int maxPassenger;

    public CruiseShip(String name, String year, int maxPassenger) {
        super(name, year);
        this.maxPassenger = maxPassenger;
    }

    @Override
    public String toString() {
        return "CruiseShip Max Passenger " + maxPassenger + " Name " + getName();
    }
    
}

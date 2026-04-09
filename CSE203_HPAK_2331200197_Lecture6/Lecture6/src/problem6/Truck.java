package problem6;

public class Truck implements IDrivable, ICargoCarrier{

    @Override
    public void dirve() {
        System.out.println("Drive by truck");
        
    }

    @Override
    public void carryCargo() {
        System.out.println("Carry cargo by truck");
        
    }
    
}

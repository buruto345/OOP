package problem6;

public class Plane implements IDrivable, ICargoCarrier, IPassengerCarrier{

    @Override
    public void dirve() {
        System.out.println("Drive by plane");
        
    }

    @Override
    public void carryCargo() {
        System.out.println("Carry cargo by plane");
        
    }

    @Override
    public void carryPassenger() {
        System.out.println("Carry passenger by plane");
        
    }
    
}

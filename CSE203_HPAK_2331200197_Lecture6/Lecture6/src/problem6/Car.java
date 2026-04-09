package problem6;

public class Car implements IDrivable, IPassengerCarrier{

    @Override
    public void dirve() {
        System.out.println("Drive by car");
        
    }

    @Override
    public void carryPassenger() {
        System.out.println("Carry passenger by car");
    }
    
    
}
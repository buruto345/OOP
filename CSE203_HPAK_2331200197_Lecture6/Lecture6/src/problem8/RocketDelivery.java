package problem8;

public class RocketDelivery implements DeliveryMethod{

    @Override
    public void process(String orderID) {
        System.out.println("Delivering order with id is "+orderID+" by Rocket");
        
    }
    
}

package problem8;

public class BikeDelivery implements DeliveryMethod{

    @Override
    public void process(String orderID) {
        System.out.println("Delivering order with id is "+orderID+" by Bike");
        
    }
    
}
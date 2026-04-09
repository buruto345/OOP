package problem5;

public class OrderFulfillment {
    private ShippingSrevice service;
    
    public OrderFulfillment(ShippingSrevice service) {
        this.service = service;
    }

    public void fulfillment() {
        service.ship();
    }   
    
}
package problem5;

public class OrderProcess {
    private PaymentMethod payment;
    private OrderVadicator orderVadicator;
    private OrderFulfillment fulfillment;
    
    public OrderProcess() {
    }
    
    public void executeOrder(Item item) {
        if (orderVadicator.check(item)) {
            payment.pay(item.getSubTotal());
            fulfillment.fulfillment();
            System.out.println("COMPLETE ORDER");
        } else {
            System.out.println("UNCOMPLETE ORDER");
        }

    
    }

    public PaymentMethod getPayment() {
        return payment;
    }

    public void setPayment(PaymentMethod payment) {
        this.payment = payment;
    }

    public OrderVadicator getOrderVadicator() {
        return orderVadicator;
    }

    public void setOrderVadicator(OrderVadicator orderVadicator) {
        this.orderVadicator = orderVadicator;
    }

    public OrderFulfillment getFulfillment() {
        return fulfillment;
    }

    public void setFulfillment(OrderFulfillment fulfillment) {
        this.fulfillment = fulfillment;
    }
}
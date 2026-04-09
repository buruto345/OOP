package problem5;

public class PositiveValueVadicator implements OrderVadicator{

    @Override
    public boolean check(Item i) {
        if (i.getUnitOnHand()>=i.getAmountOrder()) {
            return true;
        }
        return false;
    }
    
}

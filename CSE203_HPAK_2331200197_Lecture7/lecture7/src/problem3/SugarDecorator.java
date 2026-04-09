package problem3;

public class SugarDecorator extends BaseDecorator{

    public SugarDecorator(Coffee targetCoffee) {
        super(targetCoffee);
    }
    @Override
    public double getCost() {
        return super.getCost()+0.5;
    }

    @Override
    public String getDescription() {
        return super.getDescription()+" Sugar";
    }
}

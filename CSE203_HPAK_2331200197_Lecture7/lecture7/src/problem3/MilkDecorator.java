package problem3;

public class MilkDecorator extends BaseDecorator {

    public MilkDecorator(Coffee targetCoffee) {
        super(targetCoffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 1.0;
    }

    @Override
    public String getDescription() {
        return super.getDescription()+" Milk";
    }

}

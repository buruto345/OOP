package problem3;

public abstract class BaseDecorator implements Coffee{
    private Coffee targetCoffee;
    
    public BaseDecorator(Coffee targetCoffee) {
        this.targetCoffee = targetCoffee;
    }

    @Override
    public double getCost() {
        return targetCoffee.getCost();
    }

    @Override
    public String getDescription() {
        return targetCoffee.getDescription();
    }
   
}

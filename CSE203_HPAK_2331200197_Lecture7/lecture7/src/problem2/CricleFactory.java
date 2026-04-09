package problem2;

public class CricleFactory extends ShapeFactory{

    @Override
    public Shape getShape() {
        return new Circle();
    }
    
    
}

package problem1;

public class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public Double calcArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public void draw() {
        System.out.println("Draw Circle");
    }

    @Override
    public String toString() {
        return "Circle Area " + Math.round(calcArea()) ;
    }
    
}
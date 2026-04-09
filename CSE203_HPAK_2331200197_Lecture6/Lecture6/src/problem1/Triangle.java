package problem1;

public class Triangle implements Shape {
    private double edge;
    private double height;
    
    public Triangle(double edge, double height) {
        this.edge = edge;
        this.height = height;
    }

    @Override
    public Double calcArea() {
        return  (double) Math.round((edge * height) / 2);
    }

    @Override
    public void draw() {
        System.out.println("Draw Triangle");
    }

    @Override
    public String toString() {
        return "Triangle area " + calcArea();
    }
    

}

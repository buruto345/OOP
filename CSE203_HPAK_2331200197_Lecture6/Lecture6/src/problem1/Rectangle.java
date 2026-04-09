package problem1;

public class Rectangle implements Shape {
    private int length;
    private int width;
    
    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public Integer calcArea() {
        return this.length * this.width;
    }

    @Override
    public void draw() {
        System.out.println("Draw Rectangle");
        
    }

    @Override
    public String toString() {
        return "Rectangle Area " + calcArea();
    }
    
}

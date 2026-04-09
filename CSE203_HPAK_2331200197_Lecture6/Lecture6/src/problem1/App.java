package problem1;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        Shape circle = new Circle(3);
        shapes.add(circle);
        Shape rectangle = new Rectangle(2, 3);
        shapes.add(rectangle);
        Shape triangle = new Triangle(3,4);
        shapes.add(triangle);
        for (Shape shape : shapes) {
            shape.draw();
            System.out.println(shape);
            System.out.println();
        }
    }
}

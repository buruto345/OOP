package problem2;

public class App {
    public static void main(String[] args) {
        ShapeFactory factory;

        // Circle 
        // Gọi factory của đối tượng muốn tạo
        factory = new CricleFactory();
        Shape shape = factory.getShape();
        shape.draw();

        // Rectangle
        factory = new RectangleFactory();
        Shape shape2 = factory.getShape();
        shape2.draw();

        // Square
        factory = new SquareFactory();
        Shape shape3 = factory.getShape();
        shape3.draw();
    }
}

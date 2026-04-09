package Problem3;

public class Area {
    
    public Area() {
    }

    public static final double calculateArea(double radius) {
        return Math.round(Math.PI * Math.pow(radius, 2));
    }

    public static final double calculateArea(int width, int length) {
        return  width * length;
    }

    public static final double calculateArea(double high, double radius) {
        return Math.round(Math.PI * Math.pow(radius, 2) * high);
    }

}

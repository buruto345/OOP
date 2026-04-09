package Problem6;

public class Die {
    private int sides;
    private int value;

    public Die(int sides) {
        this.sides = sides;
    }

    public void roll() {
        this.value = (int) (Math.random() * sides) + 1;  // nhân với số mặt và cộng 1 để giá trị từ 1 đến số mặt
    }

    public int getValue() {
        return value;
    }

    public int getSides() {
        return sides;
    }

}
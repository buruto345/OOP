package Problem7;
import Problem6.Die;
public class Player {
    private static final int START_POINT = 50;
    private int currentPoint;
    private String name;
    private Die die;

    public Player(String name, Die die) {
        this.name = name;
        this.die = die;
        this.currentPoint = START_POINT;
    }

    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    public int getPoint () {
        return currentPoint;
    }
    public int getPointDie() {
        die.roll();
        return die.getValue();
    }
    
    public void updatePoint() {
        this.currentPoint -= getPointDie();
        if (currentPoint<=0) {
            this.currentPoint*=(-1);
        }
    }
    public void comparePoint(int currentPoint) {
        this.currentPoint = currentPoint;
    }

    public int getCurrentPoint() {
        return currentPoint;
    }
}
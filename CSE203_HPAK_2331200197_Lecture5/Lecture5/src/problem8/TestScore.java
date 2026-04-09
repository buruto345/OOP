package problem8;

import java.util.ArrayList;
import java.util.List;

public class TestScore {

    private List<Integer> scoreList;

    public TestScore() {
        scoreList = new ArrayList<>();
    }

    public void add (int score) {
        if (score<0 || score>100) {
            // vì IllegalArgumentException kế thừa từ RuntimeException -> Unchecked 
            // RuntimeException có thể là bug
            throw new IllegalArgumentException("Wrong Input");
        }
        scoreList.add(score);
    }

    public double average () {
        double total = 0;
        for (Integer integer : scoreList) {
            total += integer;
        }
        return Math.round(total/scoreList.size());
    }

    @Override
    public String toString() {
        return "TestScore average " + average();
    }

    
    
}
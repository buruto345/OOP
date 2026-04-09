package problem9;

import java.util.ArrayList;
import java.util.List;

public class TestScore {

    private List<Integer> scoreList;

    public TestScore() {
        scoreList = new ArrayList<>();
    }

    public void add (int score) throws InvalidTestScore {
        if (score<0 || score>100) {
            // InvalidTestScore là Checked nên phải có throw
            // lỗi người gọi có thể sửa được
            throw new InvalidTestScore("Wrong Input The score has to be between 0 and 100");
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
package problem7;

import java.util.ArrayList;
import java.util.List;

public class MyList <T extends Comparable<T>> {
    private List<T> list;

    public MyList() {
        list = new ArrayList<>();
    }
    public void add (T elem) {
        list.add(elem);
    }
    public T smallest () {
        T minNum = list.get(0);
        for (T num : list) {
            if (minNum.compareTo(num)>0) {
                minNum = num;
            }
        }
        return minNum;
    }

    public T largest () {
        T maxNum = list.get(0);
        for (T num : list) {
            if (maxNum.compareTo(num) < 0) {
                maxNum = num;
            }
        }

        return maxNum;
    }
}

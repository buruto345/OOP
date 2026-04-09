package problem6;

import java.util.ArrayList;
import java.util.List;

public class MyList<T extends Number> {
    private List<T> list;

    public MyList() {
        list = new ArrayList<>();
    }

    public void add (T number) {
        list.add(number);
    }

    public T smallest () {
        T minNum = list.get(0);
        for (T num : list) {
            // T extend Number nên chỗ này đang là so sánh 2 đối tượng nên phải dùng hàm này
            // không thể dùng "< > =" vì nó chỉ dùng cho kiểu dữ liểu primitive
            if (minNum.doubleValue()>num.doubleValue()) {
                minNum = num;
            }
        }
        return minNum;
    }

    public T largest () {
        T maxNum = list.get(0);
        for (T num : list) {
            if (maxNum.doubleValue() < num.doubleValue()) {
                maxNum = num;
            }
        }

        return maxNum;
    }
    
}

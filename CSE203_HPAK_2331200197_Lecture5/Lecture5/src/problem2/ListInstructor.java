package problem2;

import java.util.HashMap;
import java.util.List;

public class ListInstructor {
    private HashMap<Long, Instructor> intrucMap;
    private List<Instructor> instrucList;

    public ListInstructor() {
        intrucMap = new HashMap<>();
    }

    public void addMap(long id, Instructor instructor) {
        if (intrucMap.get(id) == null) {
            intrucMap.put(id, instructor);
        }
    }

    public void searchInstruc(long id) {
        if (intrucMap.containsKey(id)) {
            System.out.println(intrucMap.get(id));
        } else {
            System.out.println("The instructor is not in system");
        }
    }
}

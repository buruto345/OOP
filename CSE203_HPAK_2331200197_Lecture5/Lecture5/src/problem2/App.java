package problem2;

public class App {
    public static void main(String[] args) {
        ListInstructor list = new ListInstructor();
        Instructor instrc1 = new Instructor("B", 11234);
        Instructor instrc2 = new Instructor("A", 11233);
        Instructor instrc3 = new Instructor("K", 10234);

        list.addMap(11233, instrc2);
        list.addMap(11234, instrc1);
        list.addMap(10234, instrc3);

        // Tìm Instructor B
        list.searchInstruc(11234);

        // Tìm Intrustor không có trong hệ thống
        list.searchInstruc(11237);

    }
}

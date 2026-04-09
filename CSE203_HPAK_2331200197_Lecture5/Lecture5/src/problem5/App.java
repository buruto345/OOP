package problem5;

import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        WordFrequencyCount table = new WordFrequencyCount("Lecture5/src/problem5/input.txt");
        table.add();
        table.showTable();
    }
}

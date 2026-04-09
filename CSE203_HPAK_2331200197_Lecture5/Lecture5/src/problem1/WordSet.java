package problem1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class WordSet {
    private String line;
    private HashSet<Character> wordSet;
    List<Character> charList;

    public WordSet(String line) {
        this.line = line;
        this.wordSet = new HashSet<>();
    }

    public void sortingSet() {
        for (Character character : line.toCharArray()) {
            if (character != ' ') {
                wordSet.add(character);
            }

        }
        charList = new ArrayList<>(wordSet);
        // Sort dựa trên giá trị của kí tự trong bảng ASCII
        Collections.sort(charList);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Character character : charList) {
            sb.append(character).append(" ");
        }
        return sb.toString();
    }

}

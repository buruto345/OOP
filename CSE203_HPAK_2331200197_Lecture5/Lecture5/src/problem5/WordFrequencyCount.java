package problem5;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class WordFrequencyCount {
    private String fileName;
    private Map<String, Integer> wordCound;
    public WordFrequencyCount(String fileName) {
        this.fileName = fileName;
        wordCound = new TreeMap<>();
    }
    // IOException lôi liên quan đến file
    public void add () throws IOException {
        Scanner fileScanner = new Scanner(new File(fileName));
        // Hàm hasNext và next các từ được ngăn cách bởi các kí tự đặc biêt (space, tab, newline)
        while (fileScanner.hasNext()) {
            String word = fileScanner.next();
            if (wordCound.containsKey(word)) {
                wordCound.put(word, wordCound.get(word)+1);
            } else {
                wordCound.put(word, 1);
            }
        }
    }

    public void showTable () {
        StringBuilder sb = new StringBuilder();
        for(Map.Entry<String, Integer> entry : wordCound.entrySet()) {
            sb.append(entry.getKey()).
            append("\t").
            append(entry.getValue()).append("\n");
        }
        System.out.println(sb);
    }
    
}

package problem10;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileEncryption {
    private String fileInput;
    private String fileOutput;

    public FileEncryption(String fileInput, String fileOutput) {
        this.fileInput = fileInput;
        this.fileOutput = fileOutput;
    }

    public void encryption() {
        try {
            FileReader reder = new FileReader(fileInput);
            FileWriter writer = new FileWriter(fileOutput);
            while (true) {
                int data = reder.read();
                if (data == -1) {
                    break;
                }
                // đổi từng kí trong file sang giá trị theo ASCII
                char e = (char) (data + 10);
                writer.write(e);

            }
            reder.close();
            writer.close();
            System.out.println("Completed Encryption");

        } catch (IOException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}

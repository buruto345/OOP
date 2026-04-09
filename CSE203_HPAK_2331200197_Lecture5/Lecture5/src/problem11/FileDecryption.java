package problem11;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import problem10.*;

public class FileDecryption {
    private String inputFile;
    private String decryptionFile;

    public FileDecryption(String inputFile, String decryptionFile) {
        this.inputFile = inputFile;
        this.decryptionFile = decryptionFile;
    }

    public void decryption() {
        try {
            FileReader reader = new FileReader(inputFile);
            FileWriter writer = new FileWriter(decryptionFile);

            while (true) {
                int data = reader.read();
                if (data == -1) {
                    break;
                }

                char c = (char) (data - 10);
                writer.write(c);

            }
            reader.close();
            writer.close();
            System.out.println("Completed Decryption");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

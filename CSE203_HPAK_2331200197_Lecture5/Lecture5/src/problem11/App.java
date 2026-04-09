package problem11;

public class App {
    public static void main(String[] args) {
        FileDecryption decryption = new FileDecryption("Lecture5/src/problem10/outputFile.txt", 
        "Lecture5/src/problem11/decryptionFile.txt");
        decryption.decryption();
    }
}

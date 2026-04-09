package problem10;

public class App {

    public static void main(String[] args) {

        // Kiểm tra xem java đang tìm file ở đâu
        System.out.println(new java.io.File(".").getAbsolutePath());
       
        FileEncryption encryption = new FileEncryption("Lecture5/src/problem10/inputFile.txt",
        "Lecture5/src/problem10/outputFile.txt");

        encryption.encryption();
    }
}
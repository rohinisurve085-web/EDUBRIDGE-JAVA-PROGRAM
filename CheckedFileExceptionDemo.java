import java.io.FileReader;
import java.io.IOException;

public class CheckedFileExceptionDemo {
    static void openSampleFile() throws IOException {
        try (FileReader reader = new FileReader("sample.txt")) {
            System.out.println("File opened successfully.");
            reader.read();
        }
    }

    public static void main(String[] args) {
        try {
            openSampleFile();
        } catch (IOException error) {
            System.out.println("Unable to read the file: " + error.getMessage());
        }
    }
}

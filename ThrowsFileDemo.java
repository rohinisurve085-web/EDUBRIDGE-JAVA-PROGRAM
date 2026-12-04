import java.io.*;

class ThrowsFileDemo {
    static void readFile() throws IOException {
        FileReader file = new FileReader("sample.txt");
        file.close();
    }

    public static void main(String[] args) {
        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("File error");
        }
    }
}
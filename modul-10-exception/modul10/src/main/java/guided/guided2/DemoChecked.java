package guided.guided2;

import java.io.FileReader;
import java.io.IOException;

public class DemoChecked {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("data_contoh.txt");
            System.out.println("File berhasil dibuka.");
            reader.close();
        } catch (IOException e) {
            System.out.println("Terjadi checked exception (IOException): " + e.getMessage());
        }
    }
}
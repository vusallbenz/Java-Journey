import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Exercise2 {
    public static void main(String[] args) {
        try (FileReader fr = new FileReader("ab.txt");
                FileWriter fw = new FileWriter(new File("b.txt"))) {

            int charValue;
            while ((charValue = fr.read()) != -1) {
                fw.write(charValue);
            }

            System.out.println("File copied successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

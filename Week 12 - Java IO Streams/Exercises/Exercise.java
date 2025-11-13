import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class Exercise {
    public static void main(String[] args) {
        String str = "aa";
        try (InputStream fis = new FileInputStream("a.txt"); OutputStream fos = new FileOutputStream("a.txt")) {
            fos.write(str.getBytes());
        } catch (IOException e) {
            e.getCause();
        }
    }
}

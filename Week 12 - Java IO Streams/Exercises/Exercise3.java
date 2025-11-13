import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Exercise3 {
    public static void main(String[] args) {
        try (FileReader fr = new FileReader("ab.txt"); BufferedReader br = new BufferedReader(fr)) {
            String st = br.readLine();
            String[] s = st.split(",");
            System.out.println(s[1]);
        } catch (IOException e) {

        }
    }
}
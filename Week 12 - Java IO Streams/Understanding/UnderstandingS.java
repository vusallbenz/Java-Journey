import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStream;

public class UnderstandingS {
    public static void main(String args[]) {
        // ? Byte Streams

        // * FileInput/OutputStream
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream("hello.txt");
            byte[] b = { 1, 1, 2, 3, 5, 8, 13, 21, 34 };
            fos.write(b, 2, 3);
        } catch (Exception ex) {
            System.out.println("Writing error happened: " + ex);
        } finally {
            try {
                if (fos != null)
                    fos.close();
            } catch (IOException ex2) {
                System.out.println("Cannot close an output file");
            }
        }

        // * Closing inside of try block
        try (FileInputStream fis = new FileInputStream("file.txt");
                FileOutputStream foss = new FileOutputStream("file2.txt")) {

            int data;
            while ((data = fis.read()) != -1) {
                foss.write(data);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // * Data and Object Stream

        try (OutputStream os = new FileOutputStream("file.txt")) {
            DataOutputStream dos = new DataOutputStream(os);
            dos.writeDouble(2.77);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        /*
         * In Java, objects can be saved and transferred through a byte stream only
         * if they are Serializable. If we do not want eboject to be trasferred, we put
         * transient.
         */

        // * Character Streams

        try (FileReader fr = new FileReader("hello.txt");
                BufferedReader br = new BufferedReader(fr)) {
            String str = "";
            while ((str = br.readLine()) != null)
                System.out.println(str);
        } catch (IOException ex) {
            System.out.println("Reading a text file: " + ex);
        }
    }

}

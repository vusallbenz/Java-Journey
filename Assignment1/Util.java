package Assignment1;
import java.util.UUID;

public class Util {

    public static String getRandomString() {
        return UUID.randomUUID().toString().replace("-", "").toUpperCase();
    }

}

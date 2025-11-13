import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class CWExercise1 {
    public static String order(String words) {
        return Arrays.stream(words.split(" ")) // Split the input string into an array of words
                .sorted(Comparator.comparing(s -> Integer.valueOf(s.replaceAll("\\D", "")))) // Sort the words based on
                                                                                             // the extracted numbers
                .collect(Collectors.joining(" ")); // Join the sorted words back into a single string

    }

    static void test() {
        String s = "aa bb cc";

        System.out.println(Arrays.stream(s.split(" ")).reduce((s1, s2) -> s1).get());

    }

    public static void main(String[] args) {
        System.out.println(order("a2 b1 c3"));
        test();
    }
}

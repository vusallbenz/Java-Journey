import java.util.stream.Collectors;

public class CWExercise {
    static String encode(String word) {
        String worD = word.toLowerCase();
        return worD.chars().mapToObj(i -> String.valueOf((char) i))
                .map(c -> worD.indexOf(c) == worD.lastIndexOf(c) ? "(" : ")")
                .collect(Collectors.joining());
    }

    // Test
    public static void main(String[] args) {
        encode("abcd");
    }

}

/*
 * "din" => "((("
 * "recede" => "()()()"
 * "Success" => ")())())"
 * "(( @" => "))(("
 */
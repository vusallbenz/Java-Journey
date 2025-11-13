import java.util.HashMap;
import java.util.Map;

public class Exercise2 {
    private static Map<String, Character> leastCharacterCache = new HashMap<>();
    private static Map<String, Character> mostCharacterCache = new HashMap<>();

    public static void main(String[] args) {
        System.out.println(findMostAndLeastCharacter("abbccc"));
    }

    public static String findMostAndLeastCharacter(String str) {
        Character leastCharacter = ' ';
        Character mostCharacter = ' ';

        if (leastCharacterCache.containsKey(str)) {
            leastCharacter = leastCharacterCache.get(str);
        } else {
            int[] cnt = new int[128];
            int minFrequency = Integer.MAX_VALUE;

            for (char c : str.toCharArray()) {
                cnt[c]++;
                if (cnt[c] < minFrequency) {
                    minFrequency = cnt[c];
                    leastCharacter = c;
                }
            }
            leastCharacterCache.put(str, leastCharacter);
        }

        if (mostCharacterCache.containsKey(str)) {
            mostCharacter = mostCharacterCache.get(str);
        } else {
            int[] cnt = new int[128];
            int maxFrequency = Integer.MIN_VALUE;

            for (char c : str.toCharArray()) {
                cnt[c]++;
                if (cnt[c] > maxFrequency) {
                    maxFrequency = cnt[c];
                    mostCharacter = c;
                }
            }
            mostCharacterCache.put(str, mostCharacter);
        }

        return ("Least character: " + leastCharacter + "\nMost character: " + mostCharacter);
    }
}

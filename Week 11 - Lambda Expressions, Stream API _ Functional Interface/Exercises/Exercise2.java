import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Exercise2 {

    public static void main(String[] args) {

        SpecificProperty<Integer> evenIntegers = (Integer n) -> n % 2 == 0;
        Predicate<String> palindromStrings = (String s) -> s.equals(new StringBuilder(s).reverse().toString());

        List<Integer> listOfIntegers = new ArrayList<>(Arrays.asList(2, 3, 4, 5, 6));
        List<String> listOfStrings = new ArrayList<>(Arrays.asList("ababa", "book", "no"));

        System.out.println(countProperty(listOfIntegers, (Integer n) -> n % 2 == 0)); // * Same with evenIntegers
        System.out.println(evenIntegers);
        System.out.println(palindromStrings);
        System.out.println(listOfStrings);

    }

    public static <T> int countProperty(List<T> collection, SpecificProperty<T> sp) {
        int cnt = 0;
        for (T t : collection) {
            if (sp.test(t))
                cnt++;
        }
        return cnt;
    }
}

@FunctionalInterface
interface SpecificProperty<T> {
    public boolean test(T t);
}


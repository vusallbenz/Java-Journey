import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;


public class Test222 {

    public static void main(String[] args) {
        Runnable rn = () -> System.out.println(" ;");
        rn.run();

        AnotherFuncInt<String> reverseString = (String s) -> new StringBuilder(s).reverse().toString();
        AnotherFuncInt<Integer> numberOfIntegers = (Integer n) -> {
            int cnt = 1;
            while (n > 9) {
                n /= 10;
                cnt++;
            }

            return cnt;
        };
        System.out.println(reverseString.func("!SSAB"));
        System.out.println(numberOfIntegers.func(1234));

        AAnotherFuncInt<Integer, String> aafi = (Integer n) -> n.toString();
        System.out.println(aafi.func(1220023940));

        // * java.util.function package
        
        Consumer<String> cs = (String n) -> System.out.println(n);
        cs.accept("sab");

        Function<Integer, Integer> fi = (Integer n) -> n * n;
        System.out.println(fi.apply(5));

        Predicate<Integer> pi = (Integer n) -> n == 5;
        System.out.println(pi.test(5));

        Supplier<Integer> sp = () -> 5;
        System.out.println(sp.get());

        Comparator<Integer> cc = (Integer a, Integer b) -> {
            return a.compareTo(b);
        };
        System.out.println(cc.compare(2, 3));

        // * Lambda Expressions as Argument

        leFunc((String s) -> s.toLowerCase());

        // * Method references

        leFunc(Test222::upper); // Does the same thing with previous one

        // ? For each example

        Map<String, Double> hmGpa = new HashMap<String, Double>();
        hmGpa.put("Samir", 2.99);
        hmGpa.put("Aydin", 3.55);
        hmGpa.put("Nurane", 3.84);
        // just printing
        hmGpa.forEach((k, v) -> System.out.println("Student : " + k + " GPA : " + v));
        // adding some logic to the printing
        hmGpa.forEach((k, v) -> {
            if (v > 3.5)
                System.out.print("Excellent ");
            System.out.println("Student : " + k + " GPA : " + v);
        });

        // Collections.sort(list, new Comparator<Student>() {
        // @Override
        // public int compare(Student s1, Student s2) {
        // return s1.firstName.length() -
        // s2.firstName.length();
        // }
        // });

        ArrayList<String> list = new ArrayList<>(Arrays.asList("a", "b", "c"));


        Collections.sort(list, (String s1, String s2) -> s1.compareTo(s2));

    }

    public static void leFunc(LEasArgument<String> leasA) {
        System.out.println(leasA.func("Hello World"));
    }

    public static String upper(String s) {
        return s.toLowerCase();
    }

}

interface Runnable {
    abstract void run();
}

@FunctionalInterface
interface AnotherFuncInt<T> {
    public T func(T t);
}

@FunctionalInterface
interface AAnotherFuncInt<V, R> {
    public R func(V v);
}

// * Lambda Expressions as Example

@FunctionalInterface
interface LEasArgument<T> {
    public T func(T t);
}

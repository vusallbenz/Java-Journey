import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ExerciseCollection {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();

        al.add(5);
        al.add(2);
        al.add(4);
        al.add(7);

        Collections.sort(al, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a.compareTo(b);
            }
        }); // * Collections sort

        al.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a.compareTo(b);
            }
        }); // * List sort

        // Usage:
        Collections.sort(al, new IntegerComparator());

        // or

        al.sort(new IntegerComparator());

        // * class implemented Comparator sort

        Testing t = new Testing() {
            @Override
            public int testMethod(Integer a, Integer b) {
                return b;
            }
        };

        System.out.println(t.testMethod(1, 2));

        ITesting interITesting = new ITesting() {
            @Override
            public void testMethod() {
                System.out.println("Test done");
            }
        };
        interITesting.testMethod();
        // * By using anonymous class we could create instance of Interface
    }
}

class IntegerComparator implements Comparator<Integer> {
    @Override
    public int compare(Integer a, Integer b) {
        return b.compareTo(a);
    }
}

class Testing {

    // * Constructor is automatically defined as empty

    public int testMethod(Integer a, Integer b) {
        return a;
    }
}

interface ITesting {
    void testMethod();
}
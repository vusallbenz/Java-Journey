
public class Understanding {
    public static void main(String[] args) {
        Integer[] arr = { 1, 2, 3 };
        Double[] arr1 = { 1.2, 2.3 };
        NumberArrayOps<Integer> nao = new NumberArrayOps<>(arr);
        NumberArrayOps<Double> nao1 = new NumberArrayOps<>(arr1);
        System.out.println(nao.calcSum());
        System.out.println(nao1.calcSum());

        System.out.println(swapElements(arr, 1, 2));
        System.out.println(swapElements(arr1, 0, 5));

    }

    public static <T> T[] swapElements(T[] array, int index1, int index2) {
        if (index1 < 0 || index1 >= array.length || index2 < 0 || index2 >= array.length) {
            throw new IllegalArgumentException("Invalid index.");
        }

        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;

        return array;
    }

}

// T type is referring to that inside of class this type will remain the
// same(etc. if Type is Integer inside array type should be integer )
class NumberArrayOps<T extends Number> {
    T[] arr;

    public NumberArrayOps(T[] arr) {
        this.arr = arr;
    }

    public double calcSum() {
        double sum = 0;
        for (T x : arr) {
            sum += x.doubleValue();
        }
        return sum;
    }
}

class ANumberArrayOps {
    Number val;

    public <T extends Number> ANumberArrayOps(T value) {
        this.val = value;
    }
}

// * T.. values
/*
 * class A<T> {
 * public void doIt(T... values) {
 * for (T x : values)
 * System.out.println(x);
 * }
 * }
 * 
 * public class Test {
 * public static void main(String[] args) {
 * A<Integer> a = new A<Integer>();
 * a.doIt(1, 2, 3);
 * a.doIt(1, 2, 3, 4, 5, 6, 7);
 * }
 * }
 */

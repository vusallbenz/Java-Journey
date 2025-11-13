import java.awt.Point;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Exercise {
    public static void main(String[] args) {
        // Array of type int
        Integer[] intArray = { 1, 2, 3, 4, 5 };

        // Array of type double
        Double[] doubleArray = { 1.5, 2.7, 3.2, 4.1, 5.9 };

        // Array of type String
        String[] stringArray = { "apple", "banana", "orange", "grape", "kiwi" };

        // Array of type Task (Assuming Task is a custom class)
        Task[] taskArray = new Task[5];
        taskArray[0] = new Task("Task 1", 1);
        taskArray[1] = new Task("Task 2", 2);
        taskArray[2] = new Task("Task 3", 3);
        taskArray[3] = new Task("Task 4", 4);
        taskArray[4] = new Task("Task 5", 5);

        // Array of type Point (import java.awt.Point)
        Point[] pointArray = { new Point(0, 0), new Point(1, 2), new Point(3, 4), new Point(5, 6), new Point(7, 8) };

        printArray(intArray);
        printArray(doubleArray);
        printArray(stringArray);
        printArray(taskArray);
        printArray(pointArray);

        List<Integer> al = Arrays.asList(intArray);
        al.sort(new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b){
                return a.compareTo(b);
            }
        });


    }

    public static <T> void printArray(T[] arr) {
        for (T t : arr) {
            System.out.print(t.toString() + " ");
        }
        System.out.println();
    }

    public static <T> void printArray(T[] array, int lowerIndex, int upperIndex) {
        if (lowerIndex < 0 || upperIndex >= array.length || lowerIndex > upperIndex) {
            throw new IllegalArgumentException("Invalid range.");
        }

        for (int i = lowerIndex; i <= upperIndex; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void printArray(Task[] array) {
        for (int i = 0; i < array.length; i += 2) {
            if (i + 1 < array.length) {
                System.out.println(array[i] + ", " + array[i + 1]);
            } else {
                System.out.println(array[i]);
            }
        }
    }

    public static <T extends Comparable<T>> void sortArray(T[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if ((array[j].compareTo(array[j + 1])) > 0)
                    swapElements(array, j, j + 1);
            }
        }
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

class Task {
    private String name;
    private int priority;

    public Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Task [name=" + name + ", priority=" + priority + "]";
    }

}

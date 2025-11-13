import java.util.Comparator;
import java.util.PriorityQueue;

public class ExerciseQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> personQueue = new PriorityQueue<Integer>(
            new Comparator<Integer>() {
                @Override 
                public int compare(Integer a, Integer b){
                    return a.compareTo(b);
                }
            }
        );

        personQueue.add(7);
        personQueue.add(3);
        personQueue.add(3);
        personQueue.add(4);
        personQueue.add(3);

        int breadInStore = 8;

        System.out.println(calculatePersonGettingBread(personQueue, breadInStore));        

    }

    public static int calculatePersonGettingBread(PriorityQueue<Integer> personQueue, int breadInStore){
        int count = 0;

        while(!personQueue.isEmpty() && (personQueue.peek() <= breadInStore)){
            breadInStore -= personQueue.poll();
            count++;
        }

        return count;
    }
}


// ! The best exercise for Queue


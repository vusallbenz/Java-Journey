package Understanding;
public class ExerciseException {
    public static void main(String[] args) {
        try {
            Example a = new Example(-2);
            System.out.println(a);
        } catch (ExampleException e) {
            System.out.println(e.getMessage());
        }

        
    }
}


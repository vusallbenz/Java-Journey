package Exercise;

public class ExerciseException1 {
    public static void main(String[] args) {
        int a = 0;
        try {
            a = factorial(4);
        } catch (IllegalNumericalException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(a);
    }

    static int factorial(int i){
        if(i < 0) throw new IllegalNumericalException("Negative can not be input");
        else{
            if(i == 0 || i == 1) return 1;
            return factorial(i-1) * i;
        }
    }
}

class IllegalNumericalException extends RuntimeException{
    public IllegalNumericalException(String message){
        super(message); 
    }
}

// * Easy peasy



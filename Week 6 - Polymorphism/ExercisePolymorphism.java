public class ExercisePolymorphism {
    public static void main(String[] args) {
        Operand operand1 = new Operand(2, "2");
        Operand operand2 = new Operand(3, "3");

        Sum sum = new Sum(operand1, operand2);
        System.out.println(operand1.toValue());
        double result = sum.calculate(operand1, operand2);
        System.out.println(result);
    }
}

interface EvalInterface {
    double toValue();
    String toString();
}

class Operand implements EvalInterface {
    public double value;
    public String label;

    public Operand(double value, String label) {
        this.value = value;
        this.label = label;
    }

    @Override
    public double toValue() {
        return value;
    }

    @Override
    public String toString() {
        return label;
    }
}

abstract class BinaryOperation implements EvalInterface {
    private EvalInterface op1;
    private EvalInterface op2;
    private String label;

    public BinaryOperation(EvalInterface op1, EvalInterface op2, String label) {
        this.op1 = op1;
        this.op2 = op2;
        this.label = label;
    }

    protected abstract double calculate(EvalInterface op1, EvalInterface op2);

    @Override
    public double toValue() {
        return calculate(op1, op2);
    }

    @Override
    public String toString() {
        return "(" + op1.toString() + " " + label + " " + op2 + ")";
    }
}

class Sum extends BinaryOperation {
    public Sum(EvalInterface op1, EvalInterface op2) {
        super(op1, op2, "+");
    }

    @Override
    protected double calculate(EvalInterface op1, EvalInterface op2) {
        return op1.toValue() + op2.toValue();
    }
}



// * toValue of Sum and Operand is different : Operand Just returns value,
// * whilst Sum takes value of operand calculates by using calculate method and
// * uses toValue method to return calculated method; It is confusing but you can
// * understand.

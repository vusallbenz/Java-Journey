package Understanding;
public class Example extends Throwable{
    private int i;

    public Example(int i) {
        if (i < 0)
            throw new ExampleException("Testing");
        else
            this.i = i;
    }

    public int getI() {
        return i;
    }
}
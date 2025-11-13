public class Exercise1 {
    public static void main(String[] args) {
        AFuncInt afi = new AFuncInt() {
            public void apply(String s){
                System.out.println(new StringBuilder(s).reverse().toString());
            }
        };

        afi.apply("Hello");

        AFuncInt afiLE = (String s) -> System.out.println(s + " LE");

        afiLE.apply("Hello");
        
    }
}

@FunctionalInterface
interface AFuncInt {
    public void apply(String s);

    public static void print(String s) {
        System.out.println(s);
    };

    public default void print(String s1, String s2) {
        System.out.println(s1 + " " + s2);
    }

}
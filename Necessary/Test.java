package Necessary;

public class Test {
    public static void main(String[] args) {
        Customer customer = new Customer(1222, "name", 'f');
        Account account = new Account(1222, customer, 122.0);

        System.out.println(account.deposit(100.0).toString());
        System.out.println(account.withdraw(5.0).toString());

        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);

        Segment sg = new Segment(p1, p2);

        System.out.println(sg.toString());
    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercise2 {
    public static void main(String[] args) {
        List<Integer> listOfIntegers = new ArrayList<>(Arrays.asList(2, 3, 4, 5, 6));
        List<String> listOfStrings = new ArrayList<>(Arrays.asList("ababa", "book", "no"));
        List<Account> listOfAccounts = new ArrayList<>(Arrays.asList(new Account(0, 0), new Account(1, 1)));

        PropertyTest<Integer> evenPropertyTest = new EvenIntegerPropertyTest();
        PropertyTest<String> palindromPropertyTest = new PalindromePropertyTest();
        PropertyTest<Account> emptyAccounPropertyTest = new EmptyAccountPropertyTest();

        System.out.println(countPropertyMatchElements(listOfIntegers, evenPropertyTest));
        System.out.println(countPropertyMatchElements(listOfStrings, palindromPropertyTest));
        System.out.println(countPropertyMatchElements(listOfAccounts, emptyAccounPropertyTest));

        System.out.println(countPropertyMatchElements(listOfIntegers, (Integer n) -> n % 2 == 0));
    }

    static <T> int countPropertyMatchElements(List<T> listOfElements, PropertyTest<T> propertyTest) {
        int cnt = 0;
        for (T element : listOfElements) {
            if (propertyTest.testProperty(element))
                cnt++;
        }
        return cnt;
    }
}

interface PropertyTest<T> {
    boolean testProperty(T element);
}

class EvenIntegerPropertyTest implements PropertyTest<Integer> {
    @Override
    public boolean testProperty(Integer i) {
        return i % 2 == 0;
    }
}

class PalindromePropertyTest implements PropertyTest<String> {
    @Override
    public boolean testProperty(String s) {
        return s.equals(new StringBuilder(s).reverse().toString());
    }
}

class EmptyAccountPropertyTest implements PropertyTest<Account> {
    @Override
    public boolean testProperty(Account a) {
        return a.getBalance() == 0.0;
    }
}

class Account {
    private int id;
    private Customer customer;
    private double balance = 0.0;

    public Account(int id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public Account(int id, Customer customer, double balance) {
        this.id = id;
        this.customer = customer;
        this.balance = balance;
    }

    public Account(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return customer.getName() + "(" + customer.getID() + ") " + "balance = $ " + balance;
    }

    public String getCustomerNamce() {
        return customer.getName();
    }

    public Account deposit(double amount) {
        this.setBalance(balance + amount);
        return this;
    }

    public Object withdraw(double amount) {
        if (balance >= amount) {
            this.setBalance(balance - amount);
            return this;
        } else {
            return "Amount withdrawn exceeds the current balance";
        }
    }

}

class Customer {
    private int ID;
    private String name;
    private char gender; // 'm' or 'f'

    public Customer(int ID, String name, char gender) {
        this.ID = ID;
        this.name = name;
        this.gender = gender;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return name + "(" + ID + ")";
    }
}
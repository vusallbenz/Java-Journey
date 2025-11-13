package Necessary;

public class Account {
    private int id;
    private Customer customer;
    private double balance = 0.0;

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
        if(balance >= amount) {
            this.setBalance(balance - amount);
            return this;
        }
        else{
            return "Amount withdrawn exceeds the current balance";
        } 
    }

}
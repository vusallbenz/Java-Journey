package Assignment1;

public abstract class Account {
    private String id = Util.getRandomString();
    private double balance;

    public Account(double balance) {
        if (balance >= 0.0)
            this.balance = balance;
        else
            throw new IllegalAccountException("Negative amount can not be inserted");
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0.0)
            this.balance = balance;
        else
            throw new IllegalAccountException("Negative amount cannot be inserted");
    }

    public Account deposit(double amount) {

        if (amount > 0 ) {
            this.setBalance(balance + amount);
            return this;
        }else{
            throw new IllegalAccountException("Specified amount cannot be 0 or negative");
        }
    }

    public abstract Account withdraw(double amount);

}

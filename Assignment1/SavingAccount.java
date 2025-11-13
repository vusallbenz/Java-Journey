package Assignment1;

public class SavingAccount extends Account {

    private double interestRate;

    public SavingAccount( double balance, double interestRate) {
        super(balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate(){
        return interestRate;
    }

    @Override
    public Account withdraw(double amount) {
        if (amount <= this.getBalance()) {
            this.setBalance(this.getBalance() - amount);
            return this;
        } else {
            throw new IllegalAccountException("Required amount exceeds the balance");
        }
    }

}

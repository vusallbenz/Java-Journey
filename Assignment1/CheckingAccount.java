package Assignment1;

public class CheckingAccount extends Account {

    private double overDraftLimit;

    public CheckingAccount(double balance, double overDraftLimit) {
        super(balance);
        this.overDraftLimit = overDraftLimit;
    }

    @Override
    public Account withdraw(double amount) {
        if (amount <= this.getBalance()) {
            this.setBalance(this.getBalance() + overDraftLimit - amount);
            return this;
        } else {
            throw new IllegalAccountException("Required amount exceeds the balance");
        }
    }

}

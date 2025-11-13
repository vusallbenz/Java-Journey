package Assignment1;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class Customer {
    private String id;
    private String fullName;
    private List<Account> accounts;

    public Customer(String fullName) {
        this.id = Util.getRandomString();
        this.fullName = fullName;
        this.accounts = new ArrayList<>();
    }

    public Customer(String fullName, List<Account> accounts) {
        this.id = Util.getRandomString();
        this.fullName = fullName;
        this.accounts = accounts;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return fullName;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public List<Account> getAccounts(String type) {
        List<Account> filteredAccounts = new ArrayList<>();
        for (Account account : accounts) {
            if (type.equalsIgnoreCase("checking") && account instanceof CheckingAccount) {
                filteredAccounts.add(account);
            } else if (type.equalsIgnoreCase("saving") && account instanceof SavingAccount) {
                filteredAccounts.add(account);
            }
        }
        return filteredAccounts;
    }

    public double getTotalBalance() {
        double sum = 0;
        for (Account account : accounts) {
            sum += account.getBalance();
        }
        return sum;
    }

    @Override
    public String toString() {
        Iterator<Account> iterator = accounts.iterator();
        if (iterator.hasNext()) {
            return id + " " + fullName + " " + accounts.toString();
        } else {
            return id + " " + fullName;
        }
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        if (accounts.contains(account)) {
            accounts.remove(account);
            System.out.println("Specified Account has been removed.");
        } else {
            throw new IllegalAccountException("Specified account does not exist");
        }
    }

    public void removeAccount(String accountId) {
        Iterator<Account> iterator = accounts.iterator();
        boolean removed = false;
        while (iterator.hasNext()) {
            Account account = iterator.next();
            if (account.getId().equals(accountId)) {
                iterator.remove();
                removed = true;
                break; 
            }
        }
        if (removed) {
            System.out.println("Account with ID " + accountId + " has been removed.");
        } else {
            throw new IllegalAccountException("Account with specified ID does not exist");
        }
    }
    

}

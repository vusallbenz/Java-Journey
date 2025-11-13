package Assignment1;

import java.util.List;
import java.util.ArrayList;

public class BankingDemo {

    public static void main(String[] args) {
        // Accounts

        Account account1 = new SavingAccount(5000, 90);
        Account account2 = new SavingAccount(3200, 50);
        Account account3 = new CheckingAccount(4800, 40);
        Account account4 = new CheckingAccount(7500, 20);

        Account account5 = new SavingAccount(5000, 9);
        Account account6 = new SavingAccount(3200, 5);
        Account account7 = new CheckingAccount(4800, 4);
        Account account8 = new CheckingAccount(7500, 2);

        Account account9 = new CheckingAccount(6000, 6);
        Account account10 = new SavingAccount(2000, 8);

        // Lists for Accounts

        List<Account> accounts1 = new ArrayList<>(List.of(account1, account2, account3, account4));
        List<Account> accounts2 = new ArrayList<>(List.of(account5, account6, account7, account8));

        // Costumers

        Customer costumer1 = new Customer("Vusal Mammadov", accounts1);
        Customer costumer2 = new Customer("Ali Samadov", accounts2);

        Customer costumer3 = new Customer("Vali Aliyev");
        Customer costumer4 = new Customer("Ibrahim Xalilov");
        Customer costumer5 = new Customer("Hasan Mammadli");
        Customer costumer6 = new Customer("Rauf Qurbanov");
        Customer costumer7 = new Customer("Xalil Babayev");

        // List for Costumers

        List<Customer> costumers = new ArrayList<>(
                List.of(costumer1, costumer2, costumer3, costumer4, costumer5, costumer6));

        // Bank

        Banking banking = new Banking(costumers);

        testingAbstractAccountClass(account9, account10);
        testingSavingAccountClass((SavingAccount) account1, (SavingAccount) account2);
        testingCheckingAccountClass((CheckingAccount) account3, (CheckingAccount) account4);
        testingCostumerClass(costumer1, costumer2, costumer3);
        testingBankClass(banking, costumer3, costumer5, costumer6, costumer7);
    }

    public static void testingAbstractAccountClass(Account account9, Account account10) {
        account10.setBalance(2000);

        System.out.println(account9.toString());
        System.out.println(account10.toString());

        account9.deposit(1000);
        System.out.println(account9.getBalance());
        try {
            account10.deposit(-100);
        } catch (IllegalAccountException e) {
            System.out.println(e.getMessage());
        }
        System.out.printf("%s\n", "Abstract Account class tested");
    }

    public static void testingSavingAccountClass(SavingAccount account1, SavingAccount account2) {
        account1.withdraw(10);
        System.out.println(account1.getBalance());
        try {
            account2.withdraw(4000);
        } catch (IllegalAccountException e) {
            System.out.println(e.getMessage());
        }

        System.out.printf("%s\n", "Saving Account class tested");
    }

    public static void testingCheckingAccountClass(CheckingAccount account3, CheckingAccount account4) {
        account3.withdraw(3000);
        System.out.println(account3.getBalance());
        try {
            account4.withdraw(8000);
        } catch (IllegalAccountException e) {
            System.out.println(e.getMessage());
        }

        System.out.printf("%s\n", "Checking Account class tested");
    }

    public static void testingCostumerClass(Customer costumer1, Customer costumer2, Customer costumer3) {
        System.out.println(costumer1.getAccounts());

        System.out.println(costumer1.getAccounts("checking"));
        System.out.println(costumer2.getAccounts("saving"));

        System.out.printf("%s\n", "Costumer class tested");
    }

    public static void testingBankClass(Banking banking, Customer costumer3, Customer costumer5, Customer costumer6,
            Customer costumer7) {
        banking.removeCustomer(costumer6);
        System.out.println(banking.getCostumers());
        try {
            banking.removeCustomer(costumer7);
        } catch (IllegalCustomerException e) {
            System.out.println(e.getMessage());
        }

        banking.removeCustomer(costumer5.getId());
        System.out.println(banking.getCostumers());
        try {
            banking.removeCustomer(Util.getRandomString());
        } catch (IllegalCustomerException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(banking.getCustomer(costumer3.getId()).toString());
        try {
            System.out.println(banking.getCustomer(Util.getRandomString()));
        } catch (IllegalCustomerException e) {
            System.out.println(e.getMessage());
        }

        Account checkingAccount = banking.createCheckingAccount(costumer5, 5000,
                1000);
        Account savingAccount = banking.createSavingAccount(costumer6, 10000,
                0.05);

        System.out.println(checkingAccount.getBalance());
        System.out.println(savingAccount.getBalance());

        checkingAccount.deposit(2000);
        System.out.println(checkingAccount.getBalance());

        savingAccount.withdraw(500);
        System.out.println(savingAccount.getBalance());

        System.out.printf("%s\n", "Bank class tested");
    }
}
package Assignment1;

import java.util.List;
import java.util.Iterator;

public class Banking {
    private List<Customer> customers;

    public Banking(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Customer> getCostumers() {
        return customers;
    }

    public Customer getCustomer(String customerId) {
        for (Customer customer : customers) {
            if (customer.getId().equals(customerId)) {
                return customer;
            }
        }
        throw new IllegalCustomerException("Customer with specified ID does not exist");
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        if (customers.contains(customer)) {
            customers.remove(customer);
            System.out.println("Specified Customer has been removed.");
        } else {
            throw new IllegalCustomerException("Specified customer does not exist");
        }
    }

    public void removeCustomer(String customerId) {
        Iterator<Customer> iterator = customers.iterator();
        boolean removed = false;
        while (iterator.hasNext()) {
            Customer customer = iterator.next();
            if (customer.getId().equals(customerId)) {
                iterator.remove();
                removed = true;
                break;
            }
        }
        if (removed) {
            System.out.println("Account with ID " + customerId + " has been removed.");
        } else {
            throw new IllegalCustomerException("Customer with specified ID does not exist");
        }
    }

    public Account createCheckingAccount(Customer customer, double balance, double overDraftLimit) {
        if (balance >= 0) {
            Account checkingAccount = new CheckingAccount(balance, overDraftLimit);
            customer.addAccount(checkingAccount);
            return checkingAccount;
        } else
            throw new IllegalCustomerException("Negative balance can not be inserted");
    }

    public Account createSavingAccount(Customer customer, double balance, double interestRate) {
        if (balance >= 0) {
            Account savingAccount = new SavingAccount(balance, interestRate);
            customer.addAccount(savingAccount);
            return savingAccount;
        } else
            throw new IllegalCustomerException("Negative balance can not be inserted");
    }

}

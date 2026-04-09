import java.util.*;

public class BankAccount {
    private String accountNumber;
    private double balance;
    private List<String> transactions;

    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }
     public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            transactions.add("Withdrawn: " + amount);
            return true;
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }

    public void showTransactions() {
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}
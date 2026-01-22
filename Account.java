import java.util.ArrayList;

public class Account {
    private int accountNumber;
    private String name;
    private double balance;
    private ArrayList<Transaction> transactions;

    public Account(int accountNumber, String name, double initialBalance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add(new Transaction("Account Created", initialBalance));
    }

    public int getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount));
            return true;
        }
        return false;
    }

    public void printTransactions() {
        System.out.println("Transaction History for Account " + accountNumber);
        transactions.forEach(t -> System.out.println(t));
    }

    public void display() {
        System.out.println("Account No: " + accountNumber + ", Name: " + name + ", Balance: " + balance);
    }
}

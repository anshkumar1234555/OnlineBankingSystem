import java.util.ArrayList;
import java.util.Optional;

public class BankService {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account acc) {
        accounts.add(acc);
        System.out.println("Account created successfully!");
    }

    public Optional<Account> findAccount(int accountNumber) {
        return accounts.stream().filter(a -> a.getAccountNumber() == accountNumber).findFirst();
    }

    public void deposit(int accNo, double amount) {
        Optional<Account> accOpt = findAccount(accNo);
        if (accOpt.isPresent()) {
            accOpt.get().deposit(amount);
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Account not found!");
        }
    }

    public void withdraw(int accNo, double amount) {
        Optional<Account> accOpt = findAccount(accNo);
        if (accOpt.isPresent()) {
            if (accOpt.get().withdraw(amount)) {
                System.out.println("Withdrawal successful!");
            } else {
                System.out.println("Insufficient balance!");
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    public void viewAccount(int accNo) {
        Optional<Account> accOpt = findAccount(accNo);
        if (accOpt.isPresent()) {
            accOpt.get().display();
            accOpt.get().printTransactions();
        } else {
            System.out.println("Account not found!");
        }
    }

    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        accounts.forEach(a -> a.display());
    }
}

import java.util.HashMap;
import java.util.Map;
public class BankManager {
    private final Map<String, BankAccount> accounts = new HashMap<>();

    public void addAccount(BankAccount account) throws DuplicateAccountException {
        if (accounts.containsKey(account.getAccountNumber())) {
            throw new DuplicateAccountException("해당 계좌가 이미 존재합니다.");
        }
        accounts.put(account.getAccountNumber(), account);
    }

    public BankAccount findAccount(String accountNumber) throws AccountNotFoundException {
        if (!accounts.containsKey(accountNumber)) {
            throw new AccountNotFoundException("해당 계좌를 찾을 수 없습니다.");
        }
        return accounts.get(accountNumber);
    }

    public void deposit(String accountNumber, double amount) throws AccountNotFoundException {
        BankAccount account = findAccount(accountNumber);
        account.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) throws AccountNotFoundException, InsufficientBalanceException {
        BankAccount account = findAccount(accountNumber);
        account.withdraw(amount);
    }

    public void printAllAccounts() {
        for (BankAccount account : accounts.values()) {
            System.out.println("Account Number: " + account.getAccountNumber() + ", Balance: " + account.getBalance());
        }
    }
}

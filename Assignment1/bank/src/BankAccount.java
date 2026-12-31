public class BankAccount {
    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("계좌번호를 입력해야 합니다.");
        }
        requireNonNegative(initialBalance);
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        requireNonNegative(amount);
        double next = balance + amount;
        if (!Double.isFinite(next)) {
            throw new ArithmeticException("잔액 범위를 초과했습니다.");
        }
        balance = next;
    }

    protected static void requireNonNegative(double value) {
        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException("0 이상의 유한한 값만 허용합니다.");
        }
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        withdrawWithinLimit(amount, 0);
    }

    protected final void withdrawWithinLimit(double amount, double limit) throws InsufficientBalanceException {
        requireNonNegative(amount);
        if (balance - amount < -limit) {
            throw new InsufficientBalanceException("인출 가능한 금액을 초과했습니다.");
        }
        balance -= amount;
    }
}

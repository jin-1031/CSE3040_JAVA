public class SavingsAccount extends BankAccount {
    private final double interestRate;

    public SavingsAccount(String accountNumber, double initialBalance, double interestRate) {
        super(accountNumber, initialBalance);
        requireNonNegative(interestRate);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        deposit(interestRate * getBalance());
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            BankManager manager = new BankManager();

            SavingsAccount savingsAccount = new SavingsAccount("SA123", 1000, 0.05);
            manager.addAccount(savingsAccount);
            System.out.println("Savings account created: " + savingsAccount.getAccountNumber() + " with balance " + savingsAccount.getBalance());

            CheckingAccount checkingAccount = new CheckingAccount("CA123", 500, 200);
            manager.addAccount(checkingAccount);
            System.out.println("Checking account created: " + checkingAccount.getAccountNumber() + " with balance " + checkingAccount.getBalance());

            manager.deposit("SA123", 200);
            System.out.println("Deposited 200 to Savings Account. New balance: " + savingsAccount.getBalance());
            savingsAccount.applyInterest();
            System.out.println("Applied interest to Savings Account. New balance: " + savingsAccount.getBalance());

            manager.withdraw("CA123", 600);
            System.out.println("Withdrew 600 from Checking Account. New balance: " + checkingAccount.getBalance());

            manager.withdraw("CA123", 50);
            System.out.println("Withdrew 50 from Checking Account. New balance (overdraft used): " + checkingAccount.getBalance());

            System.out.println("\nAll accounts:");
            manager.printAllAccounts();

            System.out.println("\nAttempting to add a duplicate account:");
            manager.addAccount(savingsAccount);

        } catch (DuplicateAccountException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

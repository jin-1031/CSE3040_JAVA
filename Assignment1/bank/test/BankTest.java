public class BankTest {
    public static void main(String[] args) throws Exception {
        BankManager bank = new BankManager();
        SavingsAccount savings = new SavingsAccount("S", 1000, 0.05);
        bank.addAccount(savings);
        bank.deposit("S", 200);
        savings.applyInterest();
        if (savings.getBalance() != 1260) throw new AssertionError("이자");

        try {
            bank.addAccount(new BankAccount("S", 0));
            throw new AssertionError("계좌 중복");
        } catch (DuplicateAccountException expected) {
            if (bank.findAccount("S") != savings) throw new AssertionError("기존 계좌");
        }
        try {
            bank.deposit("X", 10);
            throw new AssertionError("없는 계좌");
        } catch (AccountNotFoundException expected) {
            // 미등록 계좌
        }

        CheckingAccount checking = new CheckingAccount("C", 500, 200);
        bank.addAccount(checking);
        bank.withdraw("C", 700);
        try {
            bank.withdraw("C", 1);
            throw new AssertionError("한도 초과");
        } catch (InsufficientBalanceException expected) {
            if (checking.getBalance() != -200) throw new AssertionError("한도");
        }
        for (double amount : new double[]{-1, Double.NaN, Double.POSITIVE_INFINITY}) {
            try {
                checking.withdraw(amount);
                throw new AssertionError("출금액");
            } catch (IllegalArgumentException expected) {
                if (checking.getBalance() != -200) throw new AssertionError("출금 후 잔액");
            }
            try {
                savings.deposit(amount);
                throw new AssertionError("입금액");
            } catch (IllegalArgumentException expected) {
                if (savings.getBalance() != 1260) throw new AssertionError("입금 후 잔액");
            }
        }
        System.out.println("BankTest PASS");
    }
}

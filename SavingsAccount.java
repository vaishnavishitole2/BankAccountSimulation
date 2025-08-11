package DAY5;

class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance) {
        super(accountNumber, accountHolderName, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            super.withdraw(amount);
        } else {
            transactionHistory.add("Withdrawal failed: Minimum balance requirement not met");
            System.out.println("Cannot withdraw! Maintain minimum balance of " + MIN_BALANCE);
        }
    }
}

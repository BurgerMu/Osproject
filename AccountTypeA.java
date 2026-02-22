public class AccountTypeA extends BankAccount implements Withdrawable {
    private Double dailyLimit;
    private Double todayWithdrawal;

    public AccountTypeA(String ownerName, Double initialBalance, Double dailyLimit) {
        super(ownerName, initialBalance);
        this.dailyLimit = dailyLimit;
        this.todayWithdrawal = 0.0;
    }

    @Override
    public void withdraw(double amount) {
        if (checkDailyLimit(amount) && getBalance() >= amount) {
            setBalance(getBalance() - amount);
            this.todayWithdrawal += amount;
            logTransaction("Withdrawal", amount);
            updateBalance();
        } else {
            System.out.println("Withdrawal failed: Limit exceeded or insufficient funds.");
        }
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.03; // Example interest rate logic
    }

    public void setDailyLimit(double limit) {
        this.dailyLimit = limit;
    }

    private boolean checkDailyLimit(double amount) {
        return (this.todayWithdrawal + amount) <= this.dailyLimit;
    }
}
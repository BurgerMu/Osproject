public class AccountTypeB extends BankAccount {
    private String lotteryNumber;

    public AccountTypeB(String ownerName, Double initialBalance, String lotteryNumber) {
        super(ownerName, initialBalance);
        this.lotteryNumber = lotteryNumber;
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.05; // Example interest rate logic
    }

    public boolean checkLottery(String winningNumber) {
        return this.lotteryNumber != null && this.lotteryNumber.equals(winningNumber);
    }
}
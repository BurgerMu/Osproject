import java.time.LocalDate;

public class ScheduledTransfer {
    private BankAccount fromAccount;
    private BankAccount toAccount;
    private double amount;
    private LocalDate scheduledDate;
    private boolean executed;

    public ScheduledTransfer(BankAccount fromAccount, BankAccount toAccount, double amount, LocalDate scheduledDate) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.scheduledDate = scheduledDate;
        this.executed = false;
    }

    public void execute(LocalDate today) {
        if (!executed && (scheduledDate.isEqual(today) || scheduledDate.isBefore(today))) {
             // To strictly transfer, we check if fromAccount is Withdrawable
            if (fromAccount instanceof Withdrawable && fromAccount.getBalance() >= amount) {
                ((Withdrawable) fromAccount).withdraw(amount);
                toAccount.deposit(amount);
                this.executed = true;
                System.out.println("Transfer executed successfully.");
            } else {
                System.out.println("Transfer failed.");
            }
        }
    }

    public boolean isExecuted() {
        return executed;
    }
}
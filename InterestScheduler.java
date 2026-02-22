import java.util.ArrayList;
import java.util.List;

public class InterestScheduler {
    private List<BankAccount> account;

    public InterestScheduler() {
        this.account = new ArrayList<>();
    }

    public void addAccount(BankAccount acc) { // Helper method
        this.account.add(acc);
    }

    public void postMonthlyInterest() {
        for (BankAccount acc : account) {
            double interest = acc.calculateInterest();
            if (interest > 0) {
                acc.deposit(interest);
                System.out.println("Interest of $" + interest + " posted to " + acc.getOwnerName());
            }
        }
    }
}
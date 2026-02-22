import java.util.Scanner;

public class TestBank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = null; // Declare the account variable first

        System.out.println("=== Welcome to the Banking System ===");
        System.out.print("Please enter customer name: ");
        String name = scanner.nextLine();

        System.out.print("Please enter initial deposit amount: ");
        double initialBalance = scanner.nextDouble();

        System.out.println("\n--- Select Account Type to Open ---");
        System.out.println("Press 1 : Account Type A (Daily withdrawal limit)");
        System.out.println("Press 2 : Account Type B (Lottery savings account)");
        System.out.print("Select (1 or 2): ");
        int choice = scanner.nextInt();

        // Create the account based on user choice
        if (choice == 1) {
            System.out.print("Set Daily Withdrawal Limit: ");
            double dailyLimit = scanner.nextDouble();
            account = new AccountTypeA(name, initialBalance, dailyLimit);
            System.out.println("\n>> Account Type A opened successfully! <<");
            
        } else if (choice == 2) {
            System.out.print("Set your Lottery Number: ");
            scanner.nextLine(); // Clear the empty line buffer
            String lotteryNumber = scanner.nextLine();
            account = new AccountTypeB(name, initialBalance, lotteryNumber);
            System.out.println("\n>> Account Type B opened successfully! <<");
            
        } else {
            System.out.println("Invalid selection. System will now exit.");
            System.exit(0);
        }

        // --- Post-creation Operations ---
        System.out.println("\n[ Account Summary ]");
        account.printStatement();

        // Testing the deposit system
        System.out.print("\nDo you want to make a deposit? (y/n): ");
        char doDeposit = scanner.next().charAt(0);
        if (doDeposit == 'y' || doDeposit == 'Y') {
            System.out.print("Enter amount to deposit: ");
            double amount = scanner.nextDouble();
            account.deposit(amount);
        }

        // Testing the withdrawal system (Only AccountTypeA can withdraw per UML)
        if (account instanceof AccountTypeA) {
            System.out.print("\nDo you want to make a withdrawal? (y/n): ");
            char doWithdraw = scanner.next().charAt(0);
            if (doWithdraw == 'y' || doWithdraw == 'Y') {
                System.out.print("Enter amount to withdraw: ");
                double amount = scanner.nextDouble();
                ((AccountTypeA) account).withdraw(amount);
            }
        } else {
            System.out.println("\n(Account Type B does not support standard withdrawals per system rules)");
        }

        System.out.println("\n[ Latest Account Summary ]");
        account.printStatement();
        System.out.println("\nThank you for using our services!");
        
        scanner.close(); // Close the scanner to free up resources
    }
}
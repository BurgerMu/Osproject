public abstract class BankAccount {
    // UML specifies uppercase for these variables
    private Double Balance;
    private String OwnerName;

    // Constructor added for initialization
    public BankAccount(String ownerName, Double initialBalance) {
        this.OwnerName = ownerName;
        this.Balance = initialBalance != null ? initialBalance : 0.0;
    }

    public String getOwnerName() {
        return OwnerName;
    }

    public void setOwnerName(String name) { // Note: UML lacks a parameter name, using 'name'
        this.OwnerName = name;
    }

    public void deposit(double amount) {
        this.Balance += amount;
        logTransaction("Deposit", amount);
        updateBalance();
    }

    public double getBalance() {
        return Balance;
    }

    public void updateBalance() {
        // Implementation for updating balance (e.g., database sync)
    }

    public void logTransaction(String type, double amount) {
        System.out.println("Transaction: " + type + " | Amount: " + amount);
    }

    public void printStatement() {
        System.out.println("Owner: " + OwnerName + " | Balance: $" + Balance);
    }

    // Abstract method to be implemented by subclasses
    public abstract double calculateInterest();
    
    // Protected setter added to allow subclasses to manipulate balance for withdrawals
    protected void setBalance(Double balance) {
        this.Balance = balance;
    }
}
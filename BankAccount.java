public class BankAccount {
    // Private field to store account balance
    private double balance;

    // Constructor to initialize account with optional starting balance
    public BankAccount(double initialBalance) {
        if (initialBalance > 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Initial balance must be positive. Setting balance to 0.");
        }
    }

    // Deposit method with validation
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited: %.2f | New Balance: %.2f%n", amount, balance);
        } else {
            System.out.println("Deposit amount must be greater than zero.");
        }
    }

    // Withdraw method with validation
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Withdrawal denied.");
        } else {
            balance -= amount;
            System.out.printf("Withdrew: %.2f | New Balance: %.2f%n", amount, balance);
        }
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Main method for testing
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000); // Start with ₹1000

        account.deposit(500);    // Valid deposit
        account.deposit(-50);    // Invalid deposit
        account.withdraw(200);   // Valid withdrawal
        account.withdraw(2000);  // Insufficient funds
        account.withdraw(-100);  // Invalid withdrawal

        System.out.printf("Final Balance: %.2f%n", account.getBalance());
    }
}


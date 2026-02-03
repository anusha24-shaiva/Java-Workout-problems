
// BankAccountDemo.java
public class BankAccountDemo {

    // BankAccount class definition
    static class BankAccount {
        private String accountHolderName;
        private double balance;

        // Constructor
        public BankAccount(String accountHolderName, double initialBalance) {
            if (initialBalance < 0) {
                throw new IllegalArgumentException("Initial balance cannot be negative.");
            }
            this.accountHolderName = accountHolderName;
            this.balance = initialBalance;
        }

        // Deposit method
        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Deposit amount must be positive.");
                return;
            }
            balance += amount;
            System.out.println("Deposited: ₹" + amount + " | New Balance: ₹" + balance);
        }

        // Withdraw method
        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Withdrawal amount must be positive.");
                return;
            }
            if (amount > balance) {
                System.out.println("Insufficient funds. Withdrawal failed.");
                return;
            }
            balance -= amount;
            System.out.println("Withdrew: ₹" + amount + " | New Balance: ₹" + balance);
        }

        // Display account details
        public void displayAccountInfo() {
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Current Balance: ₹" + balance);
        }
    }

    // Main method to test the BankAccount class
    public static void main(String[] args) {
        // Create a bank account object
        BankAccount account = new BankAccount("Rahul Sharma", 5000);

        // Display initial account info
        account.displayAccountInfo();

        // Perform operations
        account.deposit(1500);
        account.withdraw(2000);
        account.withdraw(6000); // This will fail due to insufficient funds

        // Final account info
        account.displayAccountInfo();
    }
}


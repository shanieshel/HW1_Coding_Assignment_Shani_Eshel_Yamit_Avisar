public class StandardAccount implements IAccount {
    // State
    private int accountNumber;
    private double creditLimit; // Represents a negative value (e.g., -100.0)
    private double balance;

    // Constructor
    public StandardAccount(int accountNumber, double creditLimit) {
        this.accountNumber = accountNumber;
        this.creditLimit = creditLimit;
        this.balance = 0; // New accounts start with 0 balance
    }

    @Override
    public void Deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public double Withdraw(double amount) {
        // Calculate the maximum amount available for withdrawal
        // (Balance minus the negative credit limit = Total available funds)
        // Example: 100 - (-100) = 200 available
        double maxAvailableToWithdraw = balance - creditLimit;

        double actualWithdrawn;

        if (amount <= maxAvailableToWithdraw) {
            // If the requested amount is within the limit, withdraw the full amount
            actualWithdrawn = amount;
        } else {
            // If requested amount exceeds the limit, withdraw only the maximum possible
            actualWithdrawn = maxAvailableToWithdraw;
        }

        // Update the balance
        balance -= actualWithdrawn;

        // Return the actual amount that was given to the user
        return actualWithdrawn;
    }

    @Override
    public double GetCurrentBalance() {
        return balance;
    }

    @Override
    public int GetAccountNumber() {
        return accountNumber;
    }
}
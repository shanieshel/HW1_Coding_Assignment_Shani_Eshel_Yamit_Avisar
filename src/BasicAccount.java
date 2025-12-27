public class BasicAccount implements IAccount {
    // State
    private int accountNumber;
    private double withdrawalLimit; // The maximum amount allowed per withdrawal action
    private double balance;

    // Constructor
    public BasicAccount(int accountNumber, double withdrawalLimit) {
        this.accountNumber = accountNumber;
        this.withdrawalLimit = withdrawalLimit;
        this.balance = 0; // Basic account always starts at 0 and cannot be negative
    }

    @Override
    public void Deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public double Withdraw(double amount) {
        double amountToProcess;

        // Constraint 1: Check the withdrawal limit per transaction
        if (amount > withdrawalLimit) {
            // If the user requests more than the limit, cap it at the limit
            amountToProcess = withdrawalLimit;
        } else {
            amountToProcess = amount;
        }

        double actualWithdrawn;

        // Constraint 2: Check the balance (No overdraft allowed, credit limit is 0)
        if (balance >= amountToProcess) {
            // If there is enough money in the account, proceed with the transaction
            actualWithdrawn = amountToProcess;
        } else {
            // If not enough money, withdraw only what is available (down to 0)
            actualWithdrawn = balance;
        }

        // Update the balance and return the amount given to the user
        balance -= actualWithdrawn;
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
public class PremiumAccount implements IAccount {
    // State
    private int accountNumber;
    private double balance;

    // Constructor: receives only account number (no limit needed for Premium)
    public PremiumAccount(int accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    @Override
    public void Deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public double Withdraw(double amount) {
        // Premium Account logic:
        // There is no credit limit. The user can withdraw as much as they want.
        // We simply subtract the amount from the balance (allowing deep debt).

        balance -= amount;

        // Return the full amount requested, as it is always approved.
        return amount;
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
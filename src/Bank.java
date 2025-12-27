import java.util.ArrayList;
import java.util.List;

public class Bank implements IBank {
    // State
    private List<IAccount> accounts;

    // Constructor
    public Bank() {
        this.accounts = new ArrayList<>();
    }

    // Method to open a new account
    @Override
    public void OpenAccount(IAccount account) {
        accounts.add(account);
    }

    // Method to close an account by its number
    @Override
    public void CloseAccount(int accountNumber) {
        IAccount accountToClose = null;

        for (IAccount acc : accounts) {
            if (acc.GetAccountNumber() == accountNumber) {
                accountToClose = acc;
                break;
            }
        }

        if (accountToClose != null) {
            if (accountToClose.GetCurrentBalance() < 0) {
                System.out.println("Account cannot be closed due to debt.");
            } else {
                accounts.remove(accountToClose);
            }
        }
    }

    // Returns all accounts currently in the bank
    @Override
    public List<IAccount> GetAllAccounts() {
        return accounts;
    }

    // Returns a list of all accounts that have a negative balance
    @Override
    public List<IAccount> GetAllAccountsInDebt() {
        List<IAccount> accountsInDebt = new ArrayList<>();

        for (IAccount acc : accounts) {
            if (acc.GetCurrentBalance() < 0) {
                accountsInDebt.add(acc);
            }
        }

        return accountsInDebt;
    }

    // Returns a list of accounts with a balance higher than the provided input
    @Override
    public List<IAccount> GetAllAccountsWithBalance(double balanceAbove) {
        List<IAccount> richAccounts = new ArrayList<>();

        for (IAccount acc : accounts) {
            if (acc.GetCurrentBalance() > balanceAbove) {
                richAccounts.add(acc);
            }
        }

        return richAccounts;
    }
}
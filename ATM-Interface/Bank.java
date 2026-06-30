import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;

    public Bank() {

        accounts = new ArrayList<>();

        // Sample Accounts
        accounts.add(new Account("A101", "1234", 10000));
        accounts.add(new Account("A102", "5678", 8000));
        accounts.add(new Account("A103", "1111", 15000));
    }

    // Login Authentication
    public Account authenticate(String userId, String pin) {

        for (Account account : accounts) {

            if (account.getUserId().equals(userId)
                    && account.getPin().equals(pin)) {

                return account;
            }
        }

        return null;
    }

    // Find Account by User ID
    public Account findAccount(String userId) {

        for (Account account : accounts) {

            if (account.getUserId().equals(userId)) {
                return account;
            }
        }

        return null;
    }

    // Get All Accounts
    public ArrayList<Account> getAccounts() {
        return accounts;
    }
}
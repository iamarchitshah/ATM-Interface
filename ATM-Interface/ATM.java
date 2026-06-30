import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner scanner;

    public ATM(Bank bank) {
        this.bank = bank;
        scanner = new Scanner(System.in);
    }

    public void start() {

        int attempts = 0;
        Account currentAccount = null;

        while (attempts < 3) {

            System.out.println("\n========== ATM LOGIN ==========");

            System.out.print("User ID: ");
            String userId = scanner.nextLine();

            System.out.print("PIN: ");
            String pin = scanner.nextLine();

            currentAccount = bank.authenticate(userId, pin);

            if (currentAccount != null) {
                System.out.println("\nLogin Successful!");
                break;
            } else {
                attempts++;
                System.out.println("Invalid User ID or PIN.");
                System.out.println("Remaining Attempts: " + (3 - attempts));
            }
        }

        if (currentAccount == null) {
            System.out.println("\nToo many failed attempts.");
            System.out.println("Account Locked!");
            return;
        }

        int choice;

        do {

            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Balance");
            System.out.println("6. Quit");

            System.out.print("Enter Choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    showHistory(currentAccount);
                    break;

                case 2:
                    withdraw(currentAccount);
                    break;

                case 3:
                    deposit(currentAccount);
                    break;

                case 4:
                    transfer(currentAccount);
                    break;

                case 5:
                    System.out.println("Current Balance: ₹" + currentAccount.getBalance());
                    break;

                case 6:
                    System.out.println("\nThank You for Using Our ATM.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);

    }

    private void deposit(Account account) {

        System.out.print("Enter Amount: ₹");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount.");
            return;
        }

        account.deposit(amount);

        account.addTransaction(
                new Transaction("Deposit",
                        amount,
                        "Cash Deposit"));

        System.out.println("Deposit Successful.");
    }

    private void withdraw(Account account) {

        System.out.print("Enter Amount: ₹");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount.");
            return;
        }

        if (account.withdraw(amount)) {

            account.addTransaction(
                    new Transaction("Withdraw",
                            amount,
                            "ATM Withdrawal"));

            System.out.println("Please Collect Your Cash.");

        } else {

            System.out.println("Insufficient Funds.");
        }
    }

    private void transfer(Account sender) {

        scanner.nextLine();

        System.out.print("Enter Receiver User ID: ");
        String receiverId = scanner.nextLine();

        Account receiver = bank.findAccount(receiverId);

        if (receiver == null) {
            System.out.println("Receiver Not Found.");
            return;
        }

        System.out.print("Enter Amount: ₹");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount.");
            return;
        }

        if (!sender.withdraw(amount)) {
            System.out.println("Insufficient Funds.");
            return;
        }

        receiver.deposit(amount);

        sender.addTransaction(
                new Transaction(
                        "Transfer",
                        amount,
                        "Transferred to " + receiverId));

        receiver.addTransaction(
                new Transaction(
                        "Received",
                        amount,
                        "Received from " + sender.getUserId()));

        System.out.println("Transfer Successful.");
    }

    private void showHistory(Account account) {

        if (account.getTransactions().isEmpty()) {
            System.out.println("No Transactions Yet.");
            return;
        }

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        for (Transaction t : account.getTransactions()) {
            System.out.println(t);
        }
    }

}
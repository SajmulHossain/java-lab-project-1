abstract class Account implements TransactionService {
    private String phoneNumber;
    private String holderName;
    private double balance;
    private String pin;

    protected String[] transactions = new String[100];
    protected int tIndex = 0;

    public Account(String phoneNumber, String holderName, double balance, String pin) {
        this.phoneNumber = phoneNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.pin = pin;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public String getPin() {
        return pin;
    }

    protected void addTransaction(String msg) {
        if (tIndex < transactions.length) {
            transactions[tIndex++] = msg;
        }
    }

    public void cashIn(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        double before = getBalance();
        setBalance(before + amount);

        addTransaction("Cash-In: +" + amount +
                " | Before: " + before +
                " | After: " + getBalance());

        System.out.println("Cash-In Successful!");
        System.out.println("Before Balance: " + before);
        System.out.println("Added: " + amount);
        System.out.println("Current Balance: " + getBalance());
    }

    public void showTransactions() {
        System.out.println("\n===== TRANSACTION HISTORY =====");
        if (tIndex == 0)
            System.out.println("No transactions yet.");
        else {
            for (int i = 0; i < tIndex; i++) {
                System.out.println((i + 1) + ". " + transactions[i]);
            }
        }
    }

    public void showInfo() {
        System.out.println("\n===== ACCOUNT INFO =====");
        System.out.println("Name: " + holderName);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Balance: " + balance);
    }
}

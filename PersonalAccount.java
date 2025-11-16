class PersonalAccount extends Account {
    public PersonalAccount(String phone, String name, double bal, String pin) {
        super(phone, name, bal, pin);
    }

    @Override
    public void cashOut(double amount) {
        double fee = amount * 0.015;
        double total = amount + fee;

        if (amount <= 0 || getBalance() < total) {
            System.out.println("Insufficient Balance!");
            return;
        }

        double before = getBalance();
        setBalance(before - total);

        addTransaction("Cash-Out: -" + amount +
                " | Fee: " + fee +
                " | Before: " + before +
                " | After: " + getBalance());

        System.out.println("\n--- Cash-Out Successful ---");
        System.out.println("Before Balance: " + before);
        System.out.println("Amount: " + amount);
        System.out.println("Charge Deducted: " + fee);
        System.out.println("Current Balance: " + getBalance());
    }

    @Override
    public void sendMoney(double amount) {
        double fee = 5;
        double total = amount + fee;

        if (amount <= 0 || getBalance() < total) {
            System.out.println("Insufficient Balance!");
            return;
        }

        double before = getBalance();
        setBalance(before - total);

        addTransaction("Send Money: -" + amount +
                " | Fee: " + fee +
                " | Before: " + before +
                " | After: " + getBalance());

        System.out.println("\n--- Send Money Successful ---");
        System.out.println("Before Balance: " + before);
        System.out.println("Amount: " + amount);
        System.out.println("Charge Deducted: " + fee);
        System.out.println("Current Balance: " + getBalance());
    }
}

class AgentAccount extends Account {
    public AgentAccount(String phone, String name, double bal, String pin) {
        super(phone, name, bal, pin);
    }

    @Override
    public void cashOut(double amount) {
        if (amount <= 0 || getBalance() < amount) {
            System.out.println("Insufficient Balance!");
            return;
        }

        double before = getBalance();
        setBalance(before - amount);

        addTransaction("Agent Cash-Out: -" + amount +
                " | Before: " + before +
                " | After: " + getBalance());

        System.out.println("\nAgent Cash-Out Successful!");
        System.out.println("Before Balance: " + before);
        System.out.println("Amount: " + amount);
        System.out.println("Current Balance: " + getBalance());
    }

    @Override
    public void sendMoney(double amount) {
        if (amount <= 0 || getBalance() < amount) {
            System.out.println("Insufficient Balance!");
            return;
        }

        double before = getBalance();
        setBalance(before - amount);

        addTransaction("Agent Send Money: -" + amount +
                " | Before: " + before +
                " | After: " + getBalance());

        System.out.println("\nAgent Send Money Successful!");
        System.out.println("Before Balance: " + before);
        System.out.println("Amount: " + amount);
        System.out.println("Current Balance: " + getBalance());
    }
}

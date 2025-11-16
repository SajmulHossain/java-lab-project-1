public interface TransactionService {
    void cashIn(double amount);
    void cashOut(double amount);
    void sendMoney(double amount);
    void showTransactions();
}

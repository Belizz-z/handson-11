package latihan5_dip.good;

public class MockTransactionLogger implements TransactionLogger {
    @Override
    public void log(String transactionId, double amount, String status) {
        System.out.println("[MockTransactionLogger] LOGGING MOCK: Transaction logged for test: " + transactionId);
    }
}
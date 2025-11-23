package latihan5_dip.good;

public class MockFraudDetector implements FraudDetector {
    @Override
    public boolean checkFraud(String cardNumber, double amount) {
        System.out.println("[MockFraudDetector] FRAUD MOCK: No fraud detected.");
        return false;
    }
}
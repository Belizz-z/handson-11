package latihan5_dip.good;

public class MockPaymentGateway implements PaymentGateway {
    @Override
    public String charge(String cardNumber, double amount) {
        System.out.println("[MockPaymentGateway] CHARGE MOCK: Card charged successfully.");
        return "MOCK-TXN-1";
    }
}
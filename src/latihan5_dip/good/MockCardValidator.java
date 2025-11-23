package latihan5_dip.good;

public class MockCardValidator implements CardValidator {
    @Override
    public boolean validate(String cardNumber) {
        System.out.println("[MockCardValidator] VALIDATION MOCK: Card assumed valid.");
        return true;
    }
}
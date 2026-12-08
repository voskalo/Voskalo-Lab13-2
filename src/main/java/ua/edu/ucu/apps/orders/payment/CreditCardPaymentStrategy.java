package ua.edu.ucu.apps.orders.payment;

/** Pays with a 16-digit card number (spaces allowed) that passes the Luhn check; counts what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private static final int CARD_LENGTH = 16;

    private final String cardNumber;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber == null ? null : cardNumber.replace(" ", "");
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValid(cardNumber)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    static boolean isValid(String digits) {
        if (digits == null || digits.length() != CARD_LENGTH || !digits.chars().allMatch(Character::isDigit)) {
            return false;
        }
        int sum = 0;
        boolean doubleIt = false;
        for (int i = digits.length() - 1; i >= 0; i--) {
            int d = digits.charAt(i) - '0';
            if (doubleIt) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            sum += d;
            doubleIt = !doubleIt;
        }
        return sum % 10 == 0;
    }
}

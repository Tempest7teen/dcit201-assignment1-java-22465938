// Name: Alvin Dziedzorm Avevor
// Student ID: 22465938
// Question 1: Encapsulation

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        if (phoneNumber == null || phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0' || !isAllDigits(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (pin == null || pin.length() != 4 || !isAllDigits(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
    }

    private boolean isAllDigits(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }
}
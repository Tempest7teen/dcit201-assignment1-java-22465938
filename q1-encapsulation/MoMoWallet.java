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
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null) {
            return false;
        }
        if (to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }
    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            return false;
        }
        if (newPin == null || newPin.length() != 4 || !isAllDigits(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 1: Encapsulation

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // Private helper: only this class needs to know how a PIN is validated.
    private static boolean isValidPin(String p) {
        return p != null && p.matches("\\d{4}");
    }

    private boolean pinMatches(String attempt) {
        return attempt != null && pin.equals(attempt);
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
        if (!pinMatches(pin)) return false;
        if (amount <= 0) return false;
        if (amount > balance) return false;
        if (withdrawnToday + amount > DAILY_LIMIT) return false;
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    // Uses withdraw() and the receiver's deposit(), so every rule (PIN, balance,
    // daily limit) is checked in one place. Each wallet records one transaction.
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) return false;
        if (!withdraw(amount, pin)) return false;
        to.deposit(amount); // cannot fail: amount > 0 was already checked by withdraw()
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin) || !isValidPin(newPin)) return false;
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    // 0241234567 -> 024****567
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}

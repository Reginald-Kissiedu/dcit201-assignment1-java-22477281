// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("Valid deposit of 6000 (Ama): " + ama.deposit(6000));
        System.out.println("Invalid deposit of -50 (Ama): " + ama.deposit(-50));
        System.out.println("Invalid deposit of 0 (Ama): " + ama.deposit(0));

        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 200 with right PIN: " + ama.withdraw(200, "1234"));
        System.out.println("Withdraw -10 with right PIN: " + ama.withdraw(-10, "1234"));

        System.out.println("Transfer 300 Ama -> Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Transfer with wrong PIN: " + ama.transfer(kofi, 100, "9999"));

        System.out.println("Kofi withdraws 1000 (balance is 300): " + kofi.withdraw(1000, "4321"));

        // Ama has withdrawn/transferred 500 so far today; 4400 more would reach 4900 (ok), then 200 more breaks 5000.
        System.out.println("Ama withdraws 4400 (total today 4900): " + ama.withdraw(4400, "1234"));
        System.out.println("Ama withdraws 200 (would make 5100 > limit): " + ama.withdraw(200, "1234"));

        System.out.println("Change PIN with wrong old PIN: " + kofi.changePin("0000", "1111"));
        System.out.println("Change PIN to 3 digits: " + kofi.changePin("4321", "111"));
        System.out.println("Change PIN correctly: " + kofi.changePin("4321", "1111"));
        System.out.println("Kofi withdraws 50 with old PIN: " + kofi.withdraw(50, "4321"));
        System.out.println("Kofi withdraws 50 with new PIN: " + kofi.withdraw(50, "1111"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0201112222", "12ab");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid PIN: " + e.getMessage());
        }

        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}

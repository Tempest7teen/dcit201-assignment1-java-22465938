// Name: Alvin Dziedzorm Avevor
// Student ID: 22465938
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0501234567", "5678");

        System.out.println("Deposit 10000 into Ama: " + ama.deposit(10000));
        System.out.println("Deposit -50 into Ama: " + ama.deposit(-50));

        System.out.println("Ama withdraws 200 with wrong PIN: " + ama.withdraw(200, "0000"));
        System.out.println("Ama withdraws 500: " + ama.withdraw(500, "1234"));
        System.out.println("Ama transfers 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Kofi withdraws 5000 (more than balance): " + kofi.withdraw(5000, "5678"));
        System.out.println("Ama withdraws 4000 (breaks daily limit): " + ama.withdraw(4000, "1234"));

        System.out.println("Kofi changes PIN with wrong old PIN: " + kofi.changePin("1111", "4321"));
        System.out.println("Kofi changes PIN from 5678 to 4321: " + kofi.changePin("5678", "4321"));
        System.out.println("Kofi withdraws 100 with new PIN: " + kofi.withdraw(100, "4321"));

        try {
            MoMoWallet bad = new MoMoWallet("Yaw Asante", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());

        System.out.println(ama);
        System.out.println(kofi);
    }
}
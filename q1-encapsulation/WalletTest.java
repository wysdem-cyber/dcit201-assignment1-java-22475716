// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0557654321", "4321");

        System.out.println("--- Deposits ---");
        show("Deposit 8000", ama.deposit(8000));
        show("Deposit -50", ama.deposit(-50));
        show("Deposit 0", ama.deposit(0));

        System.out.println("--- Withdrawals and transfers ---");
        show("Withdraw 100 with wrong PIN", ama.withdraw(100, "0000"));
        show("Withdraw 0", ama.withdraw(0, "1234"));
        show("Withdraw 500", ama.withdraw(500, "1234"));
        show("Transfer 1000 to Kofi", ama.transfer(kofi, 1000, "1234"));
        show("Transfer with wrong PIN", ama.transfer(kofi, 10, "9999"));
        show("Transfer to null", ama.transfer(null, 10, "1234"));
        show("Transfer to same wallet", ama.transfer(ama, 10, "1234"));
        show("Kofi withdraws 2000 (more than balance)", kofi.withdraw(2000, "4321"));

        System.out.println("--- Daily limit: GHS " + MoMoWallet.DAILY_LIMIT + " ---");
        // Ama has used 1500 of the limit and still has 6500
        show("Withdraw 4000 (total would be 5500)", ama.withdraw(4000, "1234"));
        show("Transfer 4000 (total would be 5500)", ama.transfer(kofi, 4000, "1234"));
        show("Withdraw 3500 (total is exactly 5000)", ama.withdraw(3500, "1234"));
        show("Withdraw 1 more", ama.withdraw(1, "1234"));

        System.out.println("--- PIN change ---");
        show("Wrong old PIN", ama.changePin("0000", "5678"));
        show("New PIN not 4 digits", ama.changePin("1234", "56a8"));
        show("Valid change", ama.changePin("1234", "5678"));
        show("Withdraw 1 with old PIN", ama.withdraw(1, "1234"));
        show("Kofi changes PIN", kofi.changePin("4321", "2468"));
        show("Kofi withdraws 100 with new PIN", kofi.withdraw(100, "2468"));

        System.out.println("--- Invalid wallets ---");
        tryCreate("12345", "1234");
        tryCreate("1241234567", "1234");
        tryCreate("0241234567", "12");

        System.out.println("--- Getters ---");
        System.out.println("Owner: " + ama.getOwnerName());
        System.out.println("Phone: " + ama.getPhoneNumber());
        System.out.println("Masked phone: " + ama.getMaskedPhone());
        System.out.printf("Balance: GHS %.2f%n", ama.getBalance());
        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());

        System.out.println("--- Final wallets ---");
        System.out.println(ama);
        System.out.println(kofi);
    }

    private static void show(String action, boolean result) {
        System.out.println(action + ": " + (result ? "successful" : "rejected"));
    }

    private static void tryCreate(String phone, String pin) {
        try {
            new MoMoWallet("Test User", phone, pin);
            System.out.println("Created");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}

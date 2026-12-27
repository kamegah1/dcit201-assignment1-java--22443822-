// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 1: Encapsulation

public class WalletTest{
    public static void main(String[] args) {
        MoMoWallet lorenzo = new MoMoWallet("Lorenzo Fianoo", "0208510510", "2025");
        MoMoWallet sedem = new MoMoWallet("Sedem Cole", "0241234567", "2345");

        System.out.println("=== Testing Deposits ===");
        System.out.println("Valid depsit (6000.0): " + lorenzo.deposit(6000.0));
        System.out.println("Invalid deposit (-50.0): " + lorenzo.deposit(-50.0));
        System.out.println("Invalid deposit (0.0): " + lorenzo.deposit(0.0));

        System.out.println("\n=== Testing Withdrawals ===");
        System.out.println("Wrong PIN withdraw (100.0): " + lorenzo.withdraw(100.0, "0000"));
        System.out.println("Successful withdraw (1000.0): " + lorenzo.withdraw(1000.0, "2025"));
        System.out.println("Withdraw larger than balance (10000.0): " + lorenzo.withdraw(10000.0, "2025"));

        System.out.println("\n=== Testing Transfer ===");
        System.out.println("Transfer 500.0 to Sedem: " + lorenzo.transfer(sedem, 500.0, "2025"));
        System.out.println("Transfer to null: " + lorenzo.transfer(null, 50.0, "2025"));
        System.out.println("Transfer to self: " + lorenzo.transfer(lorenzo, 50.0, "2025"));

        System.out.println("\n=== Testing Daily Limit ===");
        // withdrawnToday for Lorenzo is currenntly 2000.0 (1500 withdraw + 500 transfer). Limit is 5000.0
        System.out.println("Withdraw 3100.0 (breaks daily limit): " + lorenzo.withdraw(3100.0, "2025"));

        System.out.println("\n=== Testing Change PIN ===");
        System.out.println("Change PIN with wrong old PIN: " + lorenzo.changePin("2025", "1234"));
        System.out.println("Change PIN to valid new PIN: " + lorenzo.changePin("2025", "1234"));
        System.out.println("Withdraw 100.0 with old PIN: " + lorenzo.withdraw(100.0, "2025"));
        System.out.println("Withdraw 100.0 with new PIN: " + lorenzo.withdraw(100.0, "1234"));

        System.out.println("\n=== Testing Invalid Phone Number ===");
        try {
            new MoMoWallet("Invalid User", "123456789", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception for invalid phone number: " + e.getMessage());
        }

        System.out.println("\n=== Final Wallet States ===");
        System.out.println(lorenzo + " | Transactions: " + lorenzo.getTransactionCount());
        System.out.println(sedem + " | Transactions: " + sedem.getTransactionCount());
    }
}
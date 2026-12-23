// RIchmond Azuntaaba
// 22475306
// Question 1


public class WalletTest {
    public static void main (String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241345674", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0558877373","4312");

        // Valid and invalid deposit
        System.out.println("Valid deposit(6000.00): " + ama.deposit(6000.00));
        System.out.println("Invalid deposit(-50.00): "+ ama.deposit(-50.00));
        System.out.println("Invalid deposit(0.00): "+ ama.deposit(0.00));

        // Withdrawal with wrong PIN
        System.out.println("Withdraw 200.00 wrong PIN: " + ama.withdraw(200.00, "9999"));
        
        // Successful withdrawal
        System.out.println("Withdraw 500.00 valid PIN: " + ama.withdraw(500.00, "1234"));

        // Transfer between wallets (plus self/null guard checks)
        System.out.println("Transfer 1200.00 Ama -> Kwame: " + ama.transfer(kwame, 1200.00,"1234"));
        System.out.println("Transfer to self reject: " + ama.transfer(ama, 100.00, "1234"));
        System.out.println("Transfer to null rejected: " + ama.transfer(null, 100.00, "1234" ));

         // Withdrawal larger than balance
        System.out.println("Withdraw larger than balance: " + ama.withdraw(5000.00, "1234"));

        // Withdrawal that breaks the daily limit (500 + 1200 already withdrawn today -> 3300 left) 
        System.out.println("Top up Kwame for daily-limit test: " + kwame.deposit(4000.00));
        System.out.println("Withdraw 3500.00 (breaks 5000 daily limit): " + ama.withdraw(3500.00, "1234"));

        // PIN change
        System.out.println("Change PIN (wrong old PIN): " + ama.changePin("0000", "2468"));
        System.out.println("Change PIN (invalid new PIN): " + ama.changePin("1234","12a4"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw 100.00 with new PIN: " + ama.withdraw(100.00, "5678"));
    
    //    Invalid phone number caught
    try {
        new MoMoWallet("Kofi Mensah", "2332412345", "1111");

    } catch (IllegalArgumentException ex) {
        System.out.println("Caught invalid phone number: " + ex.getMessage());

    }

    // Final states
    System.out.println("\n--- Final Wallet States ---");
    System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
    System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());

    }
}



// Name: Nuvor Lilian Makafui
// Student ID: [22443498]
// Question: 1 - Encapsulation

public class WalletTest {

    public static void main(String[] args) {



    
// Creating two wallets
MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");

MoMoWallet wallet2 = new MoMoWallet("Kojo Mensah", "0559876543", "5678");

// Testing deposits
System.out.println("Valid deposit: " + wallet1.deposit(6000));

System.out.println("Invalid deposit: " + wallet1.deposit(0));

System.out.println("Ama's balance: GHS " + wallet1.getBalance());

// Testing withdrawals
System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));

System.out.println("Successful withdrawal: " + wallet1.withdraw(1000, "1234"));

System.out.println("Withdrawal above balance: " + wallet1.withdraw(10000, "1234"));

System.out.println("Withdrawal exceeding daily limit: " + wallet1.withdraw(4500, "1234"));

// Testing transfer
System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 2000, "1234"));

System.out.println("Ama's balance: " + wallet1.getBalance());

System.out.println("Kojo's balance: " + wallet2.getBalance());

// Testing PIN change
System.out.println("Successful PIN change: " + wallet1.changePin("1234", "4321"));

System.out.println("Wrong old PIN: " + wallet1.changePin("1234", "1111"));

// Testing invalid phone number
try {
    MoMoWallet wallet3 = new MoMoWallet("Kofi Mensah", "123456789", "1234");
} catch (IllegalArgumentException e) {
    System.out.println("Invalid phone number caught: " + e.getMessage());
}
// Printing both wallets
System.out.println("\nFinal wallet details:");

System.out.println(wallet1);

System.out.println(wallet2);

System.out.println("Ama's transaction count: " + wallet1.getTransactionCount());

System.out.println("Kojo's transaction count: " + wallet2.getTransactionCount());
}
}


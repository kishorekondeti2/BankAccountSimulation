public class Main {
    public static void main(String[] args) {
        // Create account
        Account acc1 = new Account("Kishore", 1000);

        // Perform transactions
        acc1.deposit(500);
        acc1.withdraw(300);
        acc1.deposit(200);
        acc1.withdraw(1500); // Should fail

        // Show final balance
        System.out.println("\nFinal Balance: " + acc1.getBalance());

        // Show history
        acc1.printTransactionHistory();
    }
}

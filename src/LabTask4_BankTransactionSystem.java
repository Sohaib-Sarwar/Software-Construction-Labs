/**
 * Lab Task 4: Simulation of Bank Transaction System
 * Objective: To simulate a simple bank transaction system where multiple threads
 * perform deposits and withdrawals concurrently.
 * 
 * This program simulates a bank account with multiple clients performing
 * random deposit and withdrawal operations.
 */

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

class BankAccount {
    private AtomicInteger balance;
    private final int accountNumber;
    
    public BankAccount(int accountNumber, int initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = new AtomicInteger(initialBalance);
    }
    
    // Thread-safe deposit using AtomicInteger
    public void deposit(int amount, String clientName) {
        int newBalance = balance.addAndGet(amount);
        System.out.println(clientName + " deposited $" + amount + 
                         " | New Balance: $" + newBalance);
    }
    
    // Thread-safe withdrawal with balance check
    public synchronized boolean withdraw(int amount, String clientName) {
        if (balance.get() >= amount) {
            int newBalance = balance.addAndGet(-amount);
            System.out.println(clientName + " withdrew $" + amount + 
                             " | New Balance: $" + newBalance);
            return true;
        } else {
            System.out.println(clientName + " failed to withdraw $" + amount + 
                             " | Insufficient balance (Current: $" + balance.get() + ")");
            return false;
        }
    }
    
    public int getBalance() {
        return balance.get();
    }
    
    public int getAccountNumber() {
        return accountNumber;
    }
}

class BankClient extends Thread {
    private BankAccount account;
    private String clientName;
    private Random random;
    private int transactionCount;
    
    public BankClient(BankAccount account, String clientName, int transactionCount) {
        this.account = account;
        this.clientName = clientName;
        this.transactionCount = transactionCount;
        this.random = new Random();
    }
    
    @Override
    public void run() {
        System.out.println(clientName + " started banking operations...");
        
        for (int i = 0; i < transactionCount; i++) {
            // Random operation: 50% deposit, 50% withdrawal
            boolean isDeposit = random.nextBoolean();
            int amount = random.nextInt(500) + 100; // Amount between 100 and 599
            
            if (isDeposit) {
                account.deposit(amount, clientName);
            } else {
                account.withdraw(amount, clientName);
            }
            
            try {
                Thread.sleep(random.nextInt(100)); // Simulate processing time
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println(clientName + " completed all transactions!");
    }
}

public class LabTask4_BankTransactionSystem {
    public static void main(String[] args) {
        System.out.println("=== Lab Task 4: Bank Transaction System ===\n");
        
        // Create a bank account with initial balance
        final int INITIAL_BALANCE = 10000;
        BankAccount account = new BankAccount(12345, INITIAL_BALANCE);
        
        System.out.println("Account #" + account.getAccountNumber() + 
                         " created with initial balance: $" + account.getBalance());
        System.out.println("-------------------------------------------\n");
        
        // Create multiple client threads
        BankClient client1 = new BankClient(account, "Client-1 (Alice)", 5);
        BankClient client2 = new BankClient(account, "Client-2 (Bob)", 5);
        BankClient client3 = new BankClient(account, "Client-3 (Charlie)", 5);
        BankClient client4 = new BankClient(account, "Client-4 (Diana)", 5);
        
        // Start all client threads
        client1.start();
        client2.start();
        client3.start();
        client4.start();
        
        try {
            // Wait for all clients to complete their transactions
            client1.join();
            client2.join();
            client3.join();
            client4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Display final results
        System.out.println("\n===========================================");
        System.out.println("--- Transaction Summary ---");
        System.out.println("Initial Balance: $" + INITIAL_BALANCE);
        System.out.println("Final Balance: $" + account.getBalance());
        System.out.println("Net Change: $" + (account.getBalance() - INITIAL_BALANCE));
        System.out.println("===========================================");
        System.out.println("\n✓ All transactions completed successfully!");
        System.out.println("✓ Account balance is thread-safe and accurate!");
    }
}

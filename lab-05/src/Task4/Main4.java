package Task4;

import java.util.ArrayList;
import java.util.List;

public class Main4 {

    private static final double INITIAL_BALANCE = 1000.00;
    private static final int NUM_THREADS = 10;
    private static final int TRANSACTIONS_PER_THREAD = 100;
    private static final int TOTAL_TRANSACTIONS = NUM_THREADS * TRANSACTIONS_PER_THREAD;

    public static void main(String[] args) throws InterruptedException {

        System.out.println("==========STARTING==========");
        Object nonSyncResult = runTest(false);
        BankAccount nonSyncAccount = (BankAccount) nonSyncResult;

        Object syncResult = runTest(true);
        SynchronizedBankAccount syncAccount = (SynchronizedBankAccount) syncResult;

        System.out.println("\n\n====================RESULT====================");
        System.out.println("Initial Balance: $" + String.format("%.2f", INITIAL_BALANCE));
        System.out.println("Total Transactions: " + TOTAL_TRANSACTIONS);
        System.out.println("--------------------------------------------------------------------");
        System.out.printf("NON-SYNCHRONIZED Final Balance: $%.2f\n",
                nonSyncAccount.getBalance());
        System.out.printf("SYNCHRONIZED Final Balance:     $%.2f\n",
                syncAccount.getBalance());
        System.out.println("==============================================\n");
    }

    private static Object runTest(boolean isSynchronized) throws InterruptedException {
        Object account = isSynchronized ? new SynchronizedBankAccount(INITIAL_BALANCE)
                : new BankAccount(INITIAL_BALANCE);

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < NUM_THREADS; i++) {
            ATMTransaction t;
            if (isSynchronized) {
                t = new ATMTransaction((SynchronizedBankAccount) account, TRANSACTIONS_PER_THREAD);
            } else {
                t = new ATMTransaction((BankAccount) account, TRANSACTIONS_PER_THREAD);
            }
            t.setName(isSynchronized ? "Sync-Thread-" + (i + 1) : "NonSync-Thread-" + (i + 1));
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }
        
        return account;
    }
}
package Task4;

import java.util.Random;

class ATMTransaction extends Thread {
    private Object account;
    private int numTransactions;

    public ATMTransaction(Object account, int numTransactions) {
        this.account = account;
        this.numTransactions = numTransactions;
    }

    @Override
    public void run() {
        Random random = new Random(); 
        int halfTransactions = numTransactions / 2;
        for (int i = 0; i < halfTransactions; i++) {
            double amount = random.nextDouble() * 49.0 + 1.0; 
            executeTransaction("DEPOSIT", amount);
            executeTransaction("WITHDRAW", amount);
        }
    }

    private void executeTransaction(String type, double amount) {
        if (account instanceof SynchronizedBankAccount) {
            SynchronizedBankAccount syncAccount = (SynchronizedBankAccount) account;
            if (type.equals("DEPOSIT")) {
                syncAccount.deposit(amount);
            } else {
                syncAccount.withdraw(amount);
            }
        } else if (account instanceof BankAccount) {
            BankAccount nonSyncAccount = (BankAccount) account;
            if (type.equals("DEPOSIT")) {
                nonSyncAccount.deposit(amount);
            } else {
                nonSyncAccount.withdraw(amount);
            }
        }
    }
}
package Task4;

class SynchronizedBankAccount {
    private double balance;
    private final Object lock = new Object();

    public SynchronizedBankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        synchronized (lock) {
            double oldBalance = balance;
            balance += amount;
            System.out.printf("[%s] deposited $%4.2f | Old Balance: $%6.2f | New Balance: $%6.2f\n",
                Thread.currentThread().getName(), amount, oldBalance, balance);
        }
    }

    public boolean withdraw(double amount) {
        synchronized (lock) {
            if (balance >= amount) {
                double oldBalance = balance;
                balance -= amount;
                System.out.printf("[%s] withdrew $%4.2f | Old Balance: $%6.2f | New Balance: $%6.2f\n",
                    Thread.currentThread().getName(), amount, oldBalance, balance);
                return true;
            } else {
                System.out.printf("Insufficient funds for [%s] withdrawal of" +
                    " $%4.2f | Current Balance: $%6.2f\n",
                    Thread.currentThread().getName(), amount, balance);
                return false;
            }
        }
    }

    public double getBalance() {
        synchronized (lock) {
            return balance;
        }
    }
}